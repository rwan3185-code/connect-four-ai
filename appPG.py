import streamlit as st
import random
import time

# =========================
# إعدادات اللعبة
# =========================

ROWS = 6
COLS = 7

st.set_page_config(
    page_title="Connect Four",
    page_icon="🎮",
    layout="centered"
)

# =========================
# Session State
# =========================

if "board" not in st.session_state:
    st.session_state.board = [
        [0 for _ in range(COLS)]
        for _ in range(ROWS)
    ]

if "game_over" not in st.session_state:
    st.session_state.game_over = False

if "winner" not in st.session_state:
    st.session_state.winner = ""

if "started" not in st.session_state:
    st.session_state.started = False

if "difficulty" not in st.session_state:
    st.session_state.difficulty = "Easy"

if "winning_cells" not in st.session_state:
    st.session_state.winning_cells = []

# =========================
# شاشة البداية
# =========================

if not st.session_state.started:

    st.markdown(
        """
        <h1 style='text-align:center; color:yellow;'>
        🎮 CONNECT FOUR
        </h1>
        """,
        unsafe_allow_html=True
    )

    st.write("")
    st.write("")

    difficulty = st.selectbox(
        "Choose Difficulty",
        ["Easy", "Medium"]
    )

    st.session_state.difficulty = difficulty

    if st.button("🚀 Start Game"):

        st.session_state.started = True
        st.rerun()

    st.stop()

# =========================
# رسم اللوحة
# =========================

def draw_board():

    st.markdown(
        """
        <style>

        body {
            background-color: #0b1020;
        }

        .board {
            background-color: #0057b7;
            padding: 15px;
            border-radius: 20px;
            width: fit-content;
            margin: auto;
            box-shadow: 0px 0px 30px rgba(0,0,0,0.5);
        }

        .row {
            display: flex;
        }

        .cell {
            width: 70px;
            height: 70px;
            border-radius: 50%;
            margin: 5px;
            border: 3px solid #003b7a;
            transition: all 0.3s ease;
        }

        .empty {
            background-color: white;
        }

        .player {
            background-color: red;
        }

        .ai {
            background-color: yellow;
        }

        .win {
            animation: glow 0.8s infinite alternate;
            border: 4px solid white;
        }

        @keyframes glow {

            from {
                transform: scale(1);
                box-shadow: 0 0 10px white;
            }

            to {
                transform: scale(1.1);
                box-shadow: 0 0 25px white;
            }
        }

        </style>
        """,
        unsafe_allow_html=True
    )

    st.markdown(
        f"""
        <h1 style='text-align:center; color:white;'>
        🎮 Connect Four ({st.session_state.difficulty})
        </h1>
        """,
        unsafe_allow_html=True
    )

    board_html = '<div class="board">'

    for r, row in enumerate(st.session_state.board):

        board_html += '<div class="row">'

        for c, cell in enumerate(row):

            classes = "cell "

            if cell == 0:
                classes += "empty"

            elif cell == 1:
                classes += "player"

            else:
                classes += "ai"

            if (r, c) in st.session_state.winning_cells:
                classes += " win"

            board_html += f'<div class="{classes}"></div>'

        board_html += '</div>'

    board_html += '</div>'

    st.markdown(board_html, unsafe_allow_html=True)

# =========================
# إسقاط القطعة
# =========================

def drop_piece(col, player):

    for row in range(ROWS - 1, -1, -1):

        if st.session_state.board[row][col] == 0:

            # Animation
            for fake_row in range(row + 1):

                temp = [r[:] for r in st.session_state.board]

                if fake_row > 0:
                    temp[fake_row - 1][col] = 0

                temp[fake_row][col] = player

                st.session_state.board = temp

                draw_board()

                time.sleep(0.03)

            st.session_state.board[row][col] = player
            return True

    return False

# =========================
# التحقق من الفوز
# =========================

def check_winner(player):

    board = st.session_state.board

    # أفقي
    for row in range(ROWS):

        for col in range(COLS - 3):

            cells = [
                (row, col),
                (row, col + 1),
                (row, col + 2),
                (row, col + 3)
            ]

            if all(board[r][c] == player for r, c in cells):

                st.session_state.winning_cells = cells
                return True

    # عمودي
    for row in range(ROWS - 3):

        for col in range(COLS):

            cells = [
                (row, col),
                (row + 1, col),
                (row + 2, col),
                (row + 3, col)
            ]

            if all(board[r][c] == player for r, c in cells):

                st.session_state.winning_cells = cells
                return True

    # مائل \
    for row in range(ROWS - 3):

        for col in range(COLS - 3):

            cells = [
                (row, col),
                (row + 1, col + 1),
                (row + 2, col + 2),
                (row + 3, col + 3)
            ]

            if all(board[r][c] == player for r, c in cells):

                st.session_state.winning_cells = cells
                return True

    # مائل /
    for row in range(3, ROWS):

        for col in range(COLS - 3):

            cells = [
                (row, col),
                (row - 1, col + 1),
                (row - 2, col + 2),
                (row - 3, col + 3)
            ]

            if all(board[r][c] == player for r, c in cells):

                st.session_state.winning_cells = cells
                return True

    return False

# =========================
# AI Functions
# =========================

def get_valid_columns():

    valid_cols = []

    for col in range(COLS):

        if st.session_state.board[0][col] == 0:
            valid_cols.append(col)

    return valid_cols


def simulate_move(board, col, player):

    temp_board = [row[:] for row in board]

    for row in range(ROWS - 1, -1, -1):

        if temp_board[row][col] == 0:

            temp_board[row][col] = player
            return temp_board

    return temp_board

# =========================
# AI حركة الجهاز
# =========================

def ai_move():

    valid_cols = get_valid_columns()

    # =========================
    # EASY
    # =========================

    if st.session_state.difficulty == "Easy":

        random_col = random.choice(valid_cols)
        drop_piece(random_col, 2)
        return

    # =========================
    # MEDIUM
    # =========================

    if st.session_state.difficulty == "Medium":

        # AI يفوز
        for col in valid_cols:

            temp_board = simulate_move(
                st.session_state.board,
                col,
                2
            )

            original_board = st.session_state.board
            st.session_state.board = temp_board

            if check_winner(2):

                st.session_state.board = original_board
                st.session_state.winning_cells = []

                drop_piece(col, 2)
                return

            st.session_state.board = original_board
            st.session_state.winning_cells = []

        # يمنع اللاعب
        for col in valid_cols:

            temp_board = simulate_move(
                st.session_state.board,
                col,
                1
            )

            original_board = st.session_state.board
            st.session_state.board = temp_board

            if check_winner(1):

                st.session_state.board = original_board
                st.session_state.winning_cells = []

                drop_piece(col, 2)
                return

            st.session_state.board = original_board
            st.session_state.winning_cells = []

        # حركة عشوائية
        random_col = random.choice(valid_cols)
        drop_piece(random_col, 2)

# =========================
# عرض اللعبة
# =========================

draw_board()

st.write("")

buttons = st.columns(COLS)

# =========================
# حركة اللاعب
# =========================

for col in range(COLS):

    if buttons[col].button(f"⬇️ {col+1}"):

        if not st.session_state.game_over:

            success = drop_piece(col, 1)

            if success:

                if check_winner(1):

                    st.session_state.game_over = True
                    st.session_state.winner = "🎉 YOU WIN!"

                else:

                    ai_move()

                    if check_winner(2):

                        st.session_state.game_over = True
                        st.session_state.winner = "💻 AI WINS!"

        st.rerun()

# =========================
# رسالة الفوز
# =========================

if st.session_state.game_over:

    st.markdown(
        f"""
        <h1 style='text-align:center; color:lime;'>
        {st.session_state.winner}
        </h1>
        """,
        unsafe_allow_html=True
    )

# =========================
# إعادة تشغيل
# =========================

st.write("")

if st.button("🔄 Restart Game"):

    st.session_state.board = [
        [0 for _ in range(COLS)]
        for _ in range(ROWS)
    ]

    st.session_state.game_over = False
    st.session_state.winner = ""
    st.session_state.winning_cells = []

    st.rerun()
