package ui;

import yb.q3;

/* compiled from: MixedDecoder.java */
/* loaded from: classes2.dex */
public final class m extends g {

    /* renamed from: c, reason: collision with root package name */
    public boolean f32623c;

    public m(sh.g gVar) {
        super(gVar);
        this.f32623c = true;
    }

    @Override // ui.g
    public final q3 b(sh.i iVar) {
        if (this.f32623c) {
            this.f32623c = false;
            return new q3(new zh.f(new sh.e(iVar)));
        }
        this.f32623c = true;
        return new q3(new zh.f(iVar));
    }
}
