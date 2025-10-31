package com.google.firebase.perf.util;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.activity.n;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: PreDrawListener.java */
/* loaded from: classes2.dex */
public final class g implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: a, reason: collision with root package name */
    public final Handler f10110a = new Handler(Looper.getMainLooper());

    /* renamed from: b, reason: collision with root package name */
    public final AtomicReference<View> f10111b;

    /* renamed from: c, reason: collision with root package name */
    public final Runnable f10112c;

    /* renamed from: d, reason: collision with root package name */
    public final Runnable f10113d;

    public g(View view, n nVar, n1.g gVar) {
        this.f10111b = new AtomicReference<>(view);
        this.f10112c = nVar;
        this.f10113d = gVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        View andSet = this.f10111b.getAndSet(null);
        if (andSet == null) {
            return true;
        }
        andSet.getViewTreeObserver().removeOnPreDrawListener(this);
        Handler handler = this.f10110a;
        handler.post(this.f10112c);
        handler.postAtFrontOfQueue(this.f10113d);
        return true;
    }
}
