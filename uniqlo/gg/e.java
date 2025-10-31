package gg;

import com.google.android.gms.tasks.TaskCompletionSource;
import ig.c;

/* compiled from: GetIdListener.java */
/* loaded from: classes2.dex */
public final class e implements h {

    /* renamed from: a, reason: collision with root package name */
    public final TaskCompletionSource<String> f14778a;

    public e(TaskCompletionSource<String> taskCompletionSource) {
        this.f14778a = taskCompletionSource;
    }

    @Override // gg.h
    public final boolean a(Exception exc) {
        return false;
    }

    @Override // gg.h
    public final boolean b(ig.a aVar) {
        boolean z10;
        boolean z11;
        boolean z12;
        if (aVar.f() == c.a.UNREGISTERED) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            if (aVar.f() == c.a.REGISTERED) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (!z11) {
                if (aVar.f() == c.a.REGISTER_ERROR) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (!z12) {
                    return false;
                }
            }
        }
        this.f14778a.trySetResult(aVar.f16980b);
        return true;
    }
}
