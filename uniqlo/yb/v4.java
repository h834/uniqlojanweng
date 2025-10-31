package yb;

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class v4 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f37387a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f37388b = null;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f37389c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f37390d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u5 f37391e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f37392f;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ m4 f37393i;

    public v4(m4 m4Var, AtomicReference atomicReference, String str, String str2, u5 u5Var, boolean z10) {
        this.f37387a = atomicReference;
        this.f37389c = str;
        this.f37390d = str2;
        this.f37391e = u5Var;
        this.f37392f = z10;
        this.f37393i = m4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m4 m4Var;
        m0 m0Var;
        synchronized (this.f37387a) {
            try {
                try {
                    m4Var = this.f37393i;
                    m0Var = m4Var.f37145e;
                } catch (RemoteException e10) {
                    this.f37393i.zzj().f37404i.d("(legacy) Failed to get user properties; remote exception", w0.o(this.f37388b), this.f37389c, e10);
                    this.f37387a.set(Collections.emptyList());
                }
                if (m0Var == null) {
                    m4Var.zzj().f37404i.d("(legacy) Failed to get user properties; not connected to service", w0.o(this.f37388b), this.f37389c, this.f37390d);
                    this.f37387a.set(Collections.emptyList());
                    return;
                }
                if (TextUtils.isEmpty(this.f37388b)) {
                    com.google.android.gms.common.internal.r.j(this.f37391e);
                    this.f37387a.set(m0Var.f(this.f37389c, this.f37390d, this.f37392f, this.f37391e));
                } else {
                    this.f37387a.set(m0Var.l(this.f37388b, this.f37389c, this.f37390d, this.f37392f));
                }
                this.f37393i.E();
                this.f37387a.notify();
            } finally {
                this.f37387a.notify();
            }
        }
    }
}
