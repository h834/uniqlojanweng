package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.g;
import java.lang.ref.WeakReference;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class f1<R extends com.google.android.gms.common.api.g> extends com.google.android.gms.common.api.j<R> implements com.google.android.gms.common.api.h<R> {

    /* renamed from: e, reason: collision with root package name */
    public final WeakReference f8551e;

    /* renamed from: f, reason: collision with root package name */
    public final d1 f8552f;

    /* renamed from: a, reason: collision with root package name */
    public f1 f8547a = null;

    /* renamed from: b, reason: collision with root package name */
    public com.google.android.gms.common.api.e f8548b = null;

    /* renamed from: c, reason: collision with root package name */
    public final Object f8549c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public Status f8550d = null;

    /* renamed from: g, reason: collision with root package name */
    public boolean f8553g = false;

    public f1(WeakReference weakReference) {
        Looper mainLooper;
        if (weakReference != null) {
            this.f8551e = weakReference;
            com.google.android.gms.common.api.d dVar = (com.google.android.gms.common.api.d) weakReference.get();
            if (dVar != null) {
                mainLooper = dVar.c();
            } else {
                mainLooper = Looper.getMainLooper();
            }
            this.f8552f = new d1(this, mainLooper);
            return;
        }
        throw new NullPointerException("GoogleApiClient reference must not be null");
    }

    public static final void e(com.google.android.gms.common.api.g gVar) {
        if (gVar instanceof com.google.android.gms.common.api.f) {
            try {
                ((com.google.android.gms.common.api.f) gVar).a();
            } catch (RuntimeException e10) {
                Log.w("TransformedResultImpl", "Unable to release ".concat(String.valueOf(gVar)), e10);
            }
        }
    }

    @Override // com.google.android.gms.common.api.h
    public final void a(com.google.android.gms.common.api.g gVar) {
        synchronized (this.f8549c) {
            if (gVar.getStatus().X()) {
            } else {
                b(gVar.getStatus());
                e(gVar);
            }
        }
    }

    public final void b(Status status) {
        synchronized (this.f8549c) {
            this.f8550d = status;
            d(status);
        }
    }

    public final void d(Status status) {
        synchronized (this.f8549c) {
        }
    }

    public final void c() {
    }
}
