#include <stdio.h>
#include <stdlib.h>
#include <iostream> 
#ifdef __APPLE_CC__
#include <GLUT/glut.h>
#else
#include <GL/glut.h>
#endif

int  ScreenWindowWidth = 800;
int  ScreenWindowHeight = 600;

int WorldWidth = 40;
int WorldHeight = 30;
int WorldDeep = 100;

typedef GLfloat VertexArray[3];

//-----------------------------------------------------------------
void DrawMesh(VertexArray *vertices,
	GLint       *faces,
	GLint        nFaces,
	GLint        verticesPerFace)
{
	int  j, k, n;

	n = 0;
	for (j = 0; j<nFaces; j++)
	{
		glBegin(GL_LINE_LOOP);
		glColor3f(1.0, 0.0, 0.0);
		for (k = 0; k<verticesPerFace; k++)
			glVertex3fv(vertices[faces[n++]]);
		glEnd();
	}
}

//-----------------------------------------------------------------
void DrawObject(void)
{
	static VertexArray ObjectVertices[5] =
	{ { 0.0, 0.0, 0.0 },	// vertex 0
	{ 0.0, 0.0, 1.0 },   // vertex 1
	{ 4.0, 0.0, 1.0 },   // vertex 2
	{ 4.0, 0.0, 0.0 },   // vertex 3
	{ 0.0, 6.0, 0.0 },	// vertex 4
	};

	static int ObjectFaces[7 * 3] = {
		0, 2, 1,    // face 0 (base)
		0, 3, 2,    // face 1 (base)
		2, 3, 4,    // face 3 
		1, 2, 4,    // face 4 
		0, 1, 4,    // face 5 
		0, 4, 3,    // face 6 
	};

	DrawMesh(ObjectVertices, ObjectFaces, 7, 3);
}

//-----------------------------------------------------------------
void myDisplay(void)
{
	glClearColor(1.0, 1.0, 1.0, 1.0);
	glClear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT);
glTranslatef(0, 0, -55);
	glLoadIdentity();
	glPushMatrix();

glRotatef(30, 1, 0, 0);
glRotatef(30, 0, 1, 0);
glTranslatef(15, 0, 0);

	DrawObject();

	glPopMatrix();
	glFlush();
}
//-----------------------------------------------------------------
void myReshape(int width, int height)
{
	ScreenWindowWidth = width;
	ScreenWindowHeight = height;

	glViewport(0, 0, width, height);

	glMatrixMode(GL_PROJECTION);
	glLoadIdentity();
gluPerspective(30,
(double)WorldWidth / WorldHeight,
50,
80);

	glMatrixMode(GL_MODELVIEW);
	glLoadIdentity();
}

//-----------------------------------------------------------------
int main(int argc, char **argv)
{
	glutInit(&argc, argv);
	glutInitDisplayMode(GLUT_RGBA | GLUT_SINGLE);
	glutInitWindowPosition(0, 0);
	glutInitWindowSize(ScreenWindowWidth, ScreenWindowHeight);
	glutCreateWindow("3D Transformation");
	glutDisplayFunc(myDisplay);
	glutReshapeFunc(myReshape);
	glutMainLoop();
}
