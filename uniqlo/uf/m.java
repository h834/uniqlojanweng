package uf;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.engine.GlideException;
import qf.p;

/* compiled from: GlideErrorListener.java */
/* loaded from: classes2.dex */
public final class m implements d7.d<Drawable> {

    /* renamed from: a, reason: collision with root package name */
    public final eg.i f32526a;

    /* renamed from: b, reason: collision with root package name */
    public final qf.p f32527b;

    public m(eg.i iVar, qf.p pVar) {
        this.f32526a = iVar;
        this.f32527b = pVar;
    }

    @Override // d7.d
    public final void a(GlideException glideException) {
        qf.p pVar;
        mp.t.x("Image Downloading  Error : " + glideException.getMessage() + ":" + glideException.getCause());
        if (this.f32526a != null && (pVar = this.f32527b) != null) {
            if (glideException.getLocalizedMessage().contains("Failed to decode")) {
                ((ag.m) pVar).a(p.b.IMAGE_UNSUPPORTED_FORMAT);
            } else {
                ((ag.m) pVar).a(p.b.UNSPECIFIED_RENDER_ERROR);
            }
        }
    }

    @Override // d7.d
    public final void b(Object obj) {
        mp.t.x("Image Downloading  Success : " + ((Drawable) obj));
    }
}
