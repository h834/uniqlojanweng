package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.internal.p;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class h0 {

    /* renamed from: a, reason: collision with root package name */
    public final a f8567a;

    /* renamed from: b, reason: collision with root package name */
    public final fb.d f8568b;

    public /* synthetic */ h0(a aVar, fb.d dVar) {
        this.f8567a = aVar;
        this.f8568b = dVar;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof h0)) {
            h0 h0Var = (h0) obj;
            if (com.google.android.gms.common.internal.p.a(this.f8567a, h0Var.f8567a) && com.google.android.gms.common.internal.p.a(this.f8568b, h0Var.f8568b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8567a, this.f8568b});
    }

    public final String toString() {
        p.a aVar = new p.a(this);
        aVar.a(this.f8567a, "key");
        aVar.a(this.f8568b, "feature");
        return aVar.toString();
    }
}
