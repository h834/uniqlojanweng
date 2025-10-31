package yb;

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class t4 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f37310a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f37311b = null;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f37312c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f37313d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u5 f37314e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m4 f37315f;

    public t4(m4 m4Var, AtomicReference atomicReference, String str, String str2, u5 u5Var) {
        this.f37310a = atomicReference;
        this.f37312c = str;
        this.f37313d = str2;
        this.f37314e = u5Var;
        this.f37315f = m4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m4 m4Var;
        m0 m0Var;
        synchronized (this.f37310a) {
            try {
                try {
                    m4Var = this.f37315f;
                    m0Var = m4Var.f37145e;
                } catch (RemoteException e10) {
                    this.f37315f.zzj().f37404i.d("(legacy) Failed to get conditional properties; remote exception", w0.o(this.f37311b), this.f37312c, e10);
                    this.f37310a.set(Collections.emptyList());
                }
                if (m0Var == null) {
                    m4Var.zzj().f37404i.d("(legacy) Failed to get conditional properties; not connected to service", w0.o(this.f37311b), this.f37312c, this.f37313d);
                    this.f37310a.set(Collections.emptyList());
                    return;
                }
                if (TextUtils.isEmpty(this.f37311b)) {
                    com.google.android.gms.common.internal.r.j(this.f37314e);
                    this.f37310a.set(m0Var.x(this.f37312c, this.f37313d, this.f37314e));
                } else {
                    this.f37310a.set(m0Var.u(this.f37311b, this.f37312c, this.f37313d));
                }
                this.f37315f.E();
                this.f37310a.notify();
            } finally {
                this.f37310a.notify();
            }
        }
    }
}
