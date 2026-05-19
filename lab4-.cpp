#include <iostream>
#ifdef __APPLE_CC__
#include <GLUT/glut.h>
#else
#include <GL/glut.h>
#endif

GLint WindowHeight = 400;
GLint WindowWidth  = 400;

bool firstClick = true;
int xStart, yStart;

//--------------------------------------------------
void myInit(void)
{
    glClearColor(0.0, 0.0, 1.0, 0.0); // Blue background
    glColor3f(1.0, 1.0, 1.0);        // White color
    glPointSize(4.0);

    glMatrixMode(GL_PROJECTION);
    glLoadIdentity();
    gluOrtho2D(0.0, WindowWidth, 0.0, WindowHeight);
}
//--------------------------------------------------
void myDisplay(void)
{
    glClear(GL_COLOR_BUFFER_BIT);
    glFlush();
}
//--------------------------------------------------
void drawLine(int x1, int y1, int x2, int y2)
{
    glBegin(GL_LINES);
        glVertex2i(x1, y1);
        glVertex2i(x2, y2);
    glEnd();
    glFlush();
}
//--------------------------------------------------
void myMouse(int button, int state, int x, int y)
{
    if (button == GLUT_LEFT_BUTTON && state == GLUT_DOWN)
    {
        if (firstClick)
        {
            xStart = x;
            yStart = WindowHeight - y;
            firstClick = false;
        }
        else
        {
            drawLine(xStart, yStart, x, WindowHeight - y);
            firstClick = true;
        }
    }
}
//--------------------------------------------------
void processNormalKeys(unsigned char key, int x, int y)
{
    if (key == 'q')
        exit(0);
}
//--------------------------------------------------
int main(int argc, char** argv)
{
    glutInit(&argc, argv);
    glutInitDisplayMode(GLUT_SINGLE | GLUT_RGB);
    glutInitWindowSize(WindowWidth, WindowHeight);
    glutInitWindowPosition(0, 0);
    glutCreateWindow("Draw Line with Mouse");

    glutDisplayFunc(myDisplay);
    glutMouseFunc(myMouse);
    glutKeyboardFunc(processNormalKeys);

    myInit();
    glutMainLoop();
}
