package a3;

import a3.e;
import android.opengl.GLES20;
import android.util.Log;
import androidx.media3.common.util.GlUtil;
import java.nio.FloatBuffer;

/* compiled from: ProjectionRenderer.java */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: i, reason: collision with root package name */
    public static final float[] f192i = {1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* renamed from: j, reason: collision with root package name */
    public static final float[] f193j = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 0.5f, 1.0f};

    /* renamed from: k, reason: collision with root package name */
    public static final float[] f194k = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* renamed from: a, reason: collision with root package name */
    public int f195a;

    /* renamed from: b, reason: collision with root package name */
    public a f196b;

    /* renamed from: c, reason: collision with root package name */
    public androidx.media3.common.util.b f197c;

    /* renamed from: d, reason: collision with root package name */
    public int f198d;

    /* renamed from: e, reason: collision with root package name */
    public int f199e;

    /* renamed from: f, reason: collision with root package name */
    public int f200f;

    /* renamed from: g, reason: collision with root package name */
    public int f201g;
    public int h;

    /* compiled from: ProjectionRenderer.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f202a;

        /* renamed from: b, reason: collision with root package name */
        public final FloatBuffer f203b;

        /* renamed from: c, reason: collision with root package name */
        public final FloatBuffer f204c;

        /* renamed from: d, reason: collision with root package name */
        public final int f205d;

        public a(e.b bVar) {
            float[] fArr = bVar.f190c;
            this.f202a = fArr.length / 3;
            this.f203b = GlUtil.d(fArr);
            this.f204c = GlUtil.d(bVar.f191d);
            int i10 = bVar.f189b;
            if (i10 != 1) {
                if (i10 != 2) {
                    this.f205d = 4;
                    return;
                } else {
                    this.f205d = 6;
                    return;
                }
            }
            this.f205d = 5;
        }
    }

    public static boolean b(e eVar) {
        e.b[] bVarArr = eVar.f183a.f187a;
        if (bVarArr.length != 1 || bVarArr[0].f188a != 0) {
            return false;
        }
        e.b[] bVarArr2 = eVar.f184b.f187a;
        if (bVarArr2.length != 1 || bVarArr2[0].f188a != 0) {
            return false;
        }
        return true;
    }

    public final void a() {
        try {
            androidx.media3.common.util.b bVar = new androidx.media3.common.util.b("uniform mat4 uMvpMatrix;\nuniform mat3 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec2 aTexCoords;\nvarying vec2 vTexCoords;\n// Standard transformation.\nvoid main() {\n  gl_Position = uMvpMatrix * aPosition;\n  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;\n}\n", "// This is required since the texture data is GL_TEXTURE_EXTERNAL_OES.\n#extension GL_OES_EGL_image_external : require\nprecision mediump float;\n// Standard texture rendering shader.\nuniform samplerExternalOES uTexture;\nvarying vec2 vTexCoords;\nvoid main() {\n  gl_FragColor = texture2D(uTexture, vTexCoords);\n}\n");
            this.f197c = bVar;
            this.f198d = GLES20.glGetUniformLocation(bVar.f4252a, "uMvpMatrix");
            this.f199e = GLES20.glGetUniformLocation(this.f197c.f4252a, "uTexMatrix");
            this.f200f = this.f197c.b("aPosition");
            this.f201g = this.f197c.b("aTexCoords");
            this.h = GLES20.glGetUniformLocation(this.f197c.f4252a, "uTexture");
        } catch (GlUtil.GlException e10) {
            Log.e("ProjectionRenderer", "Failed to initialize the program", e10);
        }
    }
}
