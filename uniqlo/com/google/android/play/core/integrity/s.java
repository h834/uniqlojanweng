package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: com.google.android.play:integrity@@1.3.0 */
/* loaded from: classes2.dex */
final class s {

    /* renamed from: a, reason: collision with root package name */
    private final s f9790a = this;

    /* renamed from: b, reason: collision with root package name */
    private final vd.i f9791b;

    /* renamed from: c, reason: collision with root package name */
    private final vd.i f9792c;

    /* renamed from: d, reason: collision with root package name */
    private final vd.i f9793d;

    /* renamed from: e, reason: collision with root package name */
    private final vd.i f9794e;

    /* renamed from: f, reason: collision with root package name */
    private final vd.i f9795f;

    public s(Context context, r rVar) {
        ad adVar;
        m mVar;
        m mVar2;
        if (context != null) {
            vd.h hVar = new vd.h(context);
            this.f9791b = hVar;
            adVar = ac.f9681a;
            vd.i b9 = vd.f.b(adVar);
            this.f9792c = b9;
            mVar = l.f9783a;
            au auVar = new au(hVar, mVar);
            this.f9793d = auVar;
            mVar2 = l.f9783a;
            vd.i b10 = vd.f.b(new al(hVar, b9, auVar, mVar2));
            this.f9794e = b10;
            this.f9795f = vd.f.b(new ab(b10));
            return;
        }
        throw new NullPointerException("instance cannot be null");
    }

    public final IntegrityManager a() {
        return (IntegrityManager) this.f9795f.a();
    }
}
