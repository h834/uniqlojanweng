package com.google.firebase.messaging;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: RequestDeduplicator.java */
/* loaded from: classes2.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public final Executor f10068a;

    /* renamed from: b, reason: collision with root package name */
    public final w.b f10069b = new w.b();

    public z(ExecutorService executorService) {
        this.f10068a = executorService;
    }
}
