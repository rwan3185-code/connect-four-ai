#include <iostream>
#ifdef __APPLE_CC__
#include <GLUT/glut.h>
#else


#endif

GLsizei winWidth = 400, winHeight = 400;

GLfloat red = 1.0, green = 1.0, blue = 1.0;
int currentShape = 1; // 1 = Triangle, 2 = Square

void init(void)
{
    glClearColor(0.6, 0.6, 0.6, 1.0);
    glMatrixMode(GL_PROJECTION);
    gluOrtho2D(0.0, 300.0, 0.0, 300.0);
}


void display(void)
{
    glClear(GL_COLOR_BUFFER_BIT);

    glColor3f(red, green, blue);

    if (currentShape == 1)   // Triangle
    {
        glBegin(GL_TRIANGLES);
        glVertex2i(150, 250);
        glVertex2i(50, 50);
        glVertex2i(250, 50);
        glEnd();
    }
    else if (currentShape == 2)   // Square
    {
        glBegin(GL_QUADS);
        glVertex2i(75, 75);
        glVertex2i(225, 75);
        glVertex2i(225, 225);
        glVertex2i(75, 225);
        glEnd();
    }

    glFlush();
}


void reshapeFcn(GLint newWidth, GLint newHeight)
{
    glViewport(0, 0, newWidth, newHeight);
    glMatrixMode(GL_PROJECTION);
    glLoadIdentity();
    gluOrtho2D(0.0, GLfloat(newWidth), 0.0, GLfloat(newHeight));
}

// ------------------------------------
void colorMenu(int option)
{
    switch(option)
    {
        case 1: red = 1.0; green = 0.0; blue = 0.0; break; // Red
        case 2: red = 0.0; green = 1.0; blue = 0.0; break; // Green
        case 3: red = 0.0; green = 0.0; blue = 1.0; break; // Blue
        case 4: red = 1.0; green = 1.0; blue = 1.0; break; // White
    }

    glutPostRedisplay();
}


void mainMenu(int option)
{
    currentShape = option;
    glutPostRedisplay();
}


int main(int argc, char **argv)
{
    glutInit(&argc, argv);
    glutInitDisplayMode(GLUT_SINGLE | GLUT_RGB);
    glutInitWindowPosition(200, 200);
    glutInitWindowSize(winWidth, winHeight);
    glutCreateWindow("Lab 5 - Menu Example");

    init();
    glutDisplayFunc(display);
    glutReshapeFunc(reshapeFcn);
    int colorSubMenu = glutCreateMenu(colorMenu);
    glutAddMenuEntry("Red", 1);
    glutAddMenuEntry("Green", 2);
    glutAddMenuEntry("Blue", 3);
    glutAddMenuEntry("White", 4);
    glutCreateMenu(mainMenu);
    glutAddMenuEntry("Triangle", 1);
    glutAddMenuEntry("Square", 2);
    glutAddSubMenu("Color", colorSubMenu);

    glutAttachMenu(GLUT_RIGHT_BUTTON);

    glutMainLoop();
    return 0;
}
