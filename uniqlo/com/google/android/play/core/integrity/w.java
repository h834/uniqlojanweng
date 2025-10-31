package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: com.google.android.play:integrity@@1.3.0 */
/* loaded from: classes2.dex */
final class w implements aw {

    /* renamed from: a, reason: collision with root package name */
    private final w f9797a = this;

    /* renamed from: b, reason: collision with root package name */
    private final vd.i f9798b;

    /* renamed from: c, reason: collision with root package name */
    private final vd.i f9799c;

    /* renamed from: d, reason: collision with root package name */
    private final vd.i f9800d;

    /* renamed from: e, reason: collision with root package name */
    private final vd.i f9801e;

    /* renamed from: f, reason: collision with root package name */
    private final vd.i f9802f;

    /* renamed from: g, reason: collision with root package name */
    private final vd.i f9803g;

    public w(Context context, v vVar) {
        bc bcVar;
        o oVar;
        o oVar2;
        if (context != null) {
            vd.h hVar = new vd.h(context);
            this.f9798b = hVar;
            bcVar = bb.f9734a;
            vd.i b9 = vd.f.b(bcVar);
            this.f9799c = b9;
            oVar = n.f9788a;
            au auVar = new au(hVar, oVar);
            this.f9800d = auVar;
            oVar2 = n.f9788a;
            vd.i b10 = vd.f.b(new bp(hVar, b9, auVar, oVar2));
            this.f9801e = b10;
            vd.i b11 = vd.f.b(new bu(b10));
            this.f9802f = b11;
            this.f9803g = vd.f.b(new ba(b10, b11));
            return;
        }
        throw new NullPointerException("instance cannot be null");
    }

    @Override // com.google.android.play.core.integrity.aw
    public final StandardIntegrityManager a() {
        return (StandardIntegrityManager) this.f9803g.a();
    }
}
