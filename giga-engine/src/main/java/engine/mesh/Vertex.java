package engine.mesh;

public class Vertex {

    public static final int FLOATCOUNT = 14;

    private final float x, y, z; // COORDINATES
    private final float nx, ny, nz; // NORMALS
    private final float r, g, b; // VERTEXCOLOR
    private final float u, v; // UV TEXCOORDS
    private float tx, ty, tz; // TANGENT

    public Vertex(
            float x, float y, float z,
            float r, float g, float b,
            float nx, float ny, float nz,
            float u, float v) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.r = r;
        this.g = g;
        this.b = b;
        this.nx = nx;
        this.ny = ny;
        this.nz = nz;
        this.u = u;
        this.v = v;
        this.tx = 0;
        this.ty = 0;
        this.tz = 0;
    }

    public void setTangent(float x, float y, float z) {
        tx = x;
        ty = y;
        tz = z;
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

    public float u() {
        return u;
    }

    public float v() {
        return v;
    }

    public float tx() {
        return tx;
    }

    public float ty() {
        return ty;
    }

    public float tz() {
        return tz;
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

        data[index + 9] = u;
        data[index + 10] = v;

        data[index + 11] = tx;
        data[index + 12] = ty;
        data[index + 13] = tz;
    }
}
