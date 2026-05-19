#include <iostream> 
#ifdef __APPLE_CC__
#include <GLUT/glut.h>
#else
#include <GL/glut.h>
#endif

using namespace std;

void init(void)
{
	glClearColor(0.5, 0.5, 0.5, 0.5);
	glShadeModel(GL_FLAT);
}

void drawSnowMan()
{

glColor3f(1,1,1);

// body
glPushMatrix();
glTranslatef(0,-1,0);
glutWireSphere(0.6,20,20);
glPopMatrix();

// middle
glPushMatrix();
glTranslatef(0,-0.1,0);
glutWireSphere(0.45,20,20);
glPopMatrix();

// head
glPushMatrix();
glTranslatef(0,0.7,0);
glutWireSphere(0.3,20,20);
glPopMatrix();

// nose
glPushMatrix();
glColor3f(1,0.5,0);
glTranslatef(0,0.7,0.3);
glutWireCone(0.05,0.2,10,10);
glPopMatrix();

}



void display(void)
{
	glClear(GL_COLOR_BUFFER_BIT);
	glMatrixMode(GL_MODELVIEW);
	glLoadIdentity();
	drawSnowMan();

	glutSwapBuffers();

	glutPostRedisplay();

}

void reshape(int w, int h)
{
	glViewport(0, 0, (GLsizei)w, (GLsizei)h);
	glMatrixMode(GL_PROJECTION);
	glLoadIdentity();
	glOrtho(-2, 2, -2, 2, 0, -10);
	glMatrixMode(GL_MODELVIEW);
	glLoadIdentity();
	gluLookAt(0.0, 0.0, 5.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0);
}

int main(int argc, char** argv)
{
	glutInit(&argc, argv);
	glutInitDisplayMode(GLUT_DOUBLE | GLUT_RGB);
	glutInitWindowSize(500, 500);
	glutInitWindowPosition(100, 100);
	glutCreateWindow(argv[0]);
	init();
	glutDisplayFunc(display);
	glutReshapeFunc(reshape);
	glutMainLoop();
	return 0;
}
