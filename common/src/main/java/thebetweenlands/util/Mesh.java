package thebetweenlands.util;

import java.util.ArrayList;
import java.util.List;

import thebetweenlands.util.Mesh.Triangle.Vertex;
import thebetweenlands.util.Mesh.Triangle.Vertex.Vector3D;

public class Mesh {
	public static class Triangle {
		public static class Vertex {

			public static class Vector3D {
				public final double x, y, z;

				public Vector3D(double x, double y, double z) {
					this.x = x;
					this.y = y;
					this.z = z;
				}

				public Vector3D normalized() {
					double length = Math.sqrt(this.x*this.x+this.y*this.y+this.z*this.z);
					return new Vector3D(this.x / length, this.y / length, this.z / length);
				}
			}

			public final double x, y, z;
			public final Vector3D normal;
			public final int color;

			public Vertex(double x, double y, double z, Vector3D normal, int color) {
				this.x = x;
				this.y = y;
				this.z = z;
				this.normal = normal;
				this.color = color;
			}
		}

		public final Vertex v1, v2, v3;

		public Triangle(Vertex v1, Vertex v2, Vertex v3) {
			this.v1 = v1;
			this.v2 = v2;
			this.v3 = v3;
		}
	}

	private List<Triangle> triangles;

    public Mesh(List<Triangle> triangles) {
        this.triangles = List.copyOf(triangles);
    }

    public void render(com.mojang.blaze3d.vertex.VertexConsumer output) {
        for (Triangle triangle : triangles) {
            emit(output, triangle.v1);
            emit(output, triangle.v2);
            emit(output, triangle.v3);
        }
    }

    private static void emit(com.mojang.blaze3d.vertex.VertexConsumer output, Vertex v) {
        output.addVertex((float)v.x, (float)v.y, (float)v.z).setColor(v.color)
                .setNormal((float)v.normal.x, (float)v.normal.y, (float)v.normal.z);
    }

    public void destroy() {
        triangles = List.of();
    }

    public static List<Triangle> createBoxOccluded(double x, double y, double z, double x2, double y2, double z2, boolean front, boolean back, boolean bottom, boolean top, boolean right, boolean left, int colorFront, int colorBack, int colorBottom, int colorTop, int colorRight, int colorLeft) {
		double width = x2 - x;
		double height = y2 - y;
		double depth = z2 - z;
		List<Triangle> triangles = new ArrayList<Triangle>();
		if(front) {
			//Front face
			triangles.add(new Triangle(
					new Vertex(x + width, y + height, z, new Vector3D(0, 0, 1), colorFront),
					new Vertex(x + width, y, z, new Vector3D(0, 0, 1), colorFront),
					new Vertex(x, y, z, new Vector3D(0, 0, 1), colorFront)
					));
			triangles.add(new Triangle(
					new Vertex(x, y, z, new Vector3D(0, 0, 1), colorFront),
					new Vertex(x, y + height, z, new Vector3D(0, 0, 1), colorFront),
					new Vertex(x + width, y + height, z, new Vector3D(0, 0, 1), colorFront)
					));
		}
		if(back) {
			//Back face
			triangles.add(new Triangle(
					new Vertex(x, y, z + depth, new Vector3D(0, 0, -1), colorBack),
					new Vertex(x + width, y, z + depth, new Vector3D(0, 0, -1), colorBack),
					new Vertex(x + width, y + height, z + depth, new Vector3D(0, 0, -1), colorBack)));
			triangles.add(new Triangle(
					new Vertex(x + width, y + height, z + depth, new Vector3D(0, 0, -1), colorBack),
					new Vertex(x, y + height, z + depth, new Vector3D(0, 0, -1), colorBack),
					new Vertex(x, y, z + depth, new Vector3D(0, 0, -1), colorBack)));
		}
		if(bottom) {
			//Bottom face
			triangles.add(new Triangle(
					new Vertex(x, y, z, new Vector3D(0, -1, 0), colorBottom),
					new Vertex(x + width, y, z, new Vector3D(0, -1, 0), colorBottom),
					new Vertex(x + width, y, z + depth, new Vector3D(0, -1, 0), colorBottom)));
			triangles.add(new Triangle(
					new Vertex(x + width, y, z + depth, new Vector3D(0, -1, 0), colorBottom),
					new Vertex(x, y, z + depth, new Vector3D(0, -1, 0), colorBottom),
					new Vertex(x, y, z, new Vector3D(0, -1, 0), colorBottom)));
		}
		if(top) {
			//Top face
			triangles.add(new Triangle(
					new Vertex(x + width, y + height, z + depth, new Vector3D(0, 1, 0), colorTop),
					new Vertex(x + width, y + height, z, new Vector3D(0, 1, 0), colorTop),
					new Vertex(x, y + height, z, new Vector3D(0, 1, 0), colorTop)));
			triangles.add(new Triangle(
					new Vertex(x, y + height, z, new Vector3D(0, 1, 0), colorTop),
					new Vertex(x, y + height, z + depth, new Vector3D(0, 1, 0), colorTop),
					new Vertex(x + width, y + height, z + depth, new Vector3D(0, 1, 0), colorTop)));
		}
		if(right) {
			//Right face
			triangles.add(new Triangle(
					new Vertex(x, y, z, new Vector3D(-1, 0, 0), colorRight),
					new Vertex(x, y, z + depth, new Vector3D(-1, 0, 0), colorRight),
					new Vertex(x, y + height, z + depth, new Vector3D(-1, 0, 0), colorRight)));
			triangles.add(new Triangle(
					new Vertex(x, y + height, z + depth, new Vector3D(-1, 0, 0), colorRight),
					new Vertex(x, y + height, z, new Vector3D(-1, 0, 0), colorRight),
					new Vertex(x, y, z, new Vector3D(-1, 0, 0), colorRight)));
		}
		if(left) {
			//Left face
			triangles.add(new Triangle(
					new Vertex(x + width, y + height, z + depth, new Vector3D(1, 0, 0), colorLeft),
					new Vertex(x + width, y, z + depth, new Vector3D(1, 0, 0), colorLeft),
					new Vertex(x + width, y, z, new Vector3D(1, 0, 0), colorLeft)));
			triangles.add(new Triangle(
					new Vertex(x + width, y, z, new Vector3D(1, 0, 0), colorLeft),
					new Vertex(x + width, y + height, z, new Vector3D(1, 0, 0), colorLeft),
					new Vertex(x + width, y + height, z + depth, new Vector3D(1, 0, 0), colorLeft)));
		}
		return triangles;
	}
}
