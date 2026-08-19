package engine.mesh;

public class Vertex {

    public static final int FLOATCOUNT = 9;

    private final float x, y, z;
    private final float nx, ny, nz;
    private final float r, g, b;

    public Vertex(
            float x, float y, float z,
            float r, float g, float b,
            float nx, float ny, float nz) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.r = r;
        this.g = g;
        this.b = b;
        this.nx = nx;
        this.ny = ny;
        this.nz = nz;
    }

    public float x() {
        return x;
    }

    public float y() {
        return y;
    }

    public float z() {
        return z;
    }

    public float r() {
        return r;
    }

    public float g() {
        return g;
    }

    public float b() {
        return b;
    }

    public float nx() {
        return nx;
    }

    public float ny() {
        return ny;
    }

    public float nz() {
        return nz;
    }

    public void addData(float[] data, int index) {
        data[index + 0] = x;
        data[index + 1] = y;
        data[index + 2] = z;

        data[index + 3] = r;
        data[index + 4] = g;
        data[index + 5] = b;

        data[index + 6] = nx;
        data[index + 7] = ny;
        data[index + 8] = nz;
    }
}
