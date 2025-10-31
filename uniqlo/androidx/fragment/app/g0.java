package androidx.fragment.app;

import android.os.Bundle;
import q4.c;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class g0 implements c.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3411a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3412b;

    public /* synthetic */ g0(Object obj, int i10) {
        this.f3411a = i10;
        this.f3412b = obj;
    }

    @Override // q4.c.b
    public final Bundle a() {
        int i10 = this.f3411a;
        Object obj = this.f3412b;
        switch (i10) {
            case 0:
                return ((h0) obj).Y();
            default:
                return androidx.lifecycle.e0.a((androidx.lifecycle.e0) obj);
        }
    }
}
