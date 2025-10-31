package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public abstract class l1 {

    /* renamed from: a, reason: collision with root package name */
    public final int f8589a;

    public l1(int i10) {
        this.f8589a = i10;
    }

    public static Status e(RemoteException remoteException) {
        return new Status(19, remoteException.getClass().getSimpleName() + ": " + remoteException.getLocalizedMessage(), null, null);
    }

    public abstract void a(@NonNull Status status);

    public abstract void b(@NonNull RuntimeException runtimeException);

    public abstract void c(g0 g0Var);

    public abstract void d(@NonNull x xVar, boolean z10);
}
