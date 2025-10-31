package z2;

import android.content.Context;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.util.Log;
import androidx.media3.common.util.GlUtil;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.concurrent.atomic.AtomicReference;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: VideoDecoderGLSurfaceView.java */
/* loaded from: classes.dex */
public final class d extends GLSurfaceView implements e {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f37904b = 0;

    /* renamed from: a, reason: collision with root package name */
    public final a f37905a;

    /* compiled from: VideoDecoderGLSurfaceView.java */
    /* loaded from: classes.dex */
    public static final class a implements GLSurfaceView.Renderer {

        /* renamed from: r, reason: collision with root package name */
        public static final float[] f37906r = {1.164f, 1.164f, 1.164f, 0.0f, -0.213f, 2.112f, 1.793f, -0.533f, 0.0f};

        /* renamed from: s, reason: collision with root package name */
        public static final String[] f37907s = {"y_tex", "u_tex", "v_tex"};

        /* renamed from: t, reason: collision with root package name */
        public static final FloatBuffer f37908t = GlUtil.d(new float[]{-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f});

        /* renamed from: a, reason: collision with root package name */
        public final GLSurfaceView f37909a;

        /* renamed from: b, reason: collision with root package name */
        public final int[] f37910b = new int[3];

        /* renamed from: c, reason: collision with root package name */
        public final int[] f37911c = new int[3];

        /* renamed from: d, reason: collision with root package name */
        public final int[] f37912d = new int[3];

        /* renamed from: e, reason: collision with root package name */
        public final int[] f37913e = new int[3];

        /* renamed from: f, reason: collision with root package name */
        public final AtomicReference<g2.g> f37914f = new AtomicReference<>();

        /* renamed from: i, reason: collision with root package name */
        public androidx.media3.common.util.b f37915i;

        /* renamed from: p, reason: collision with root package name */
        public int f37916p;

        /* renamed from: q, reason: collision with root package name */
        public g2.g f37917q;

        public a(GLSurfaceView gLSurfaceView) {
            this.f37909a = gLSurfaceView;
            for (int i10 = 0; i10 < 3; i10++) {
                int[] iArr = this.f37912d;
                this.f37913e[i10] = -1;
                iArr[i10] = -1;
            }
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public final void onDrawFrame(GL10 gl10) {
            g2.g andSet = this.f37914f.getAndSet(null);
            if (andSet == null && this.f37917q == null) {
                return;
            }
            if (andSet != null) {
                g2.g gVar = this.f37917q;
                if (gVar != null) {
                    gVar.getClass();
                    throw null;
                }
                this.f37917q = andSet;
            }
            this.f37917q.getClass();
            GLES20.glUniformMatrix3fv(this.f37916p, 1, false, f37906r, 0);
            throw null;
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public final void onSurfaceChanged(GL10 gl10, int i10, int i11) {
            GLES20.glViewport(0, 0, i10, i11);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public final void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            int[] iArr = this.f37911c;
            try {
                androidx.media3.common.util.b bVar = new androidx.media3.common.util.b("varying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nattribute vec4 in_pos;\nattribute vec2 in_tc_y;\nattribute vec2 in_tc_u;\nattribute vec2 in_tc_v;\nvoid main() {\n  gl_Position = in_pos;\n  interp_tc_y = in_tc_y;\n  interp_tc_u = in_tc_u;\n  interp_tc_v = in_tc_v;\n}\n", "precision mediump float;\nvarying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nuniform sampler2D y_tex;\nuniform sampler2D u_tex;\nuniform sampler2D v_tex;\nuniform mat3 mColorConversion;\nvoid main() {\n  vec3 yuv;\n  yuv.x = texture2D(y_tex, interp_tc_y).r - 0.0625;\n  yuv.y = texture2D(u_tex, interp_tc_u).r - 0.5;\n  yuv.z = texture2D(v_tex, interp_tc_v).r - 0.5;\n  gl_FragColor = vec4(mColorConversion * yuv, 1.0);\n}\n");
                this.f37915i = bVar;
                GLES20.glVertexAttribPointer(bVar.b("in_pos"), 2, 5126, false, 0, (Buffer) f37908t);
                iArr[0] = this.f37915i.b("in_tc_y");
                iArr[1] = this.f37915i.b("in_tc_u");
                iArr[2] = this.f37915i.b("in_tc_v");
                this.f37916p = GLES20.glGetUniformLocation(this.f37915i.f4252a, "mColorConversion");
                GlUtil.b();
                int[] iArr2 = this.f37910b;
                try {
                    GLES20.glGenTextures(3, iArr2, 0);
                    for (int i10 = 0; i10 < 3; i10++) {
                        androidx.media3.common.util.b bVar2 = this.f37915i;
                        GLES20.glUniform1i(GLES20.glGetUniformLocation(bVar2.f4252a, f37907s[i10]), i10);
                        GLES20.glActiveTexture(33984 + i10);
                        GlUtil.a(3553, iArr2[i10]);
                    }
                    GlUtil.b();
                } catch (GlUtil.GlException e10) {
                    Log.e("VideoDecoderGLSV", "Failed to set up the textures", e10);
                }
                GlUtil.b();
            } catch (GlUtil.GlException e11) {
                Log.e("VideoDecoderGLSV", "Failed to set up the textures and program", e11);
            }
        }
    }

    public d(Context context) {
        super(context, null);
        a aVar = new a(this);
        this.f37905a = aVar;
        setPreserveEGLContextOnPause(true);
        setEGLContextClientVersion(2);
        setRenderer(aVar);
        setRenderMode(0);
    }

    public void setOutputBuffer(g2.g gVar) {
        a aVar = this.f37905a;
        if (aVar.f37914f.getAndSet(gVar) == null) {
            aVar.f37909a.requestRender();
            return;
        }
        throw null;
    }

    @Deprecated
    public e getVideoDecoderOutputBufferRenderer() {
        return this;
    }
}
