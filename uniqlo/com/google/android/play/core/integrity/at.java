package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.play:integrity@@1.3.0 */
/* loaded from: classes2.dex */
public final class at {

    /* renamed from: a, reason: collision with root package name */
    private final vd.i f9721a;

    /* renamed from: b, reason: collision with root package name */
    private final vd.i f9722b;

    public at(vd.i iVar, vd.i iVar2) {
        this.f9721a = iVar;
        this.f9722b = iVar2;
    }

    public final as a(Activity activity, TaskCompletionSource taskCompletionSource, vd.d dVar) {
        Object a10 = this.f9721a.a();
        a10.getClass();
        k kVar = (k) this.f9722b.a();
        kVar.getClass();
        activity.getClass();
        dVar.getClass();
        return new as((Context) a10, kVar, activity, taskCompletionSource, dVar);
    }
}
