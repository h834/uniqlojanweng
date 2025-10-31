package yb;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.c;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class x4 implements ServiceConnection, c.a, c.b {

    /* renamed from: a, reason: collision with root package name */
    public volatile boolean f37434a;

    /* renamed from: b, reason: collision with root package name */
    public volatile t0 f37435b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m4 f37436c;

    public x4(m4 m4Var) {
        this.f37436c = m4Var;
    }

    @Override // com.google.android.gms.common.internal.c.a
    public final void a(Bundle bundle) {
        com.google.android.gms.common.internal.r.e("MeasurementServiceConnection.onConnected");
        synchronized (this) {
            try {
                com.google.android.gms.common.internal.r.j(this.f37435b);
                this.f37436c.zzl().r(new eb.n(this, this.f37435b.getService(), 5));
            } catch (DeadObjectException | IllegalStateException unused) {
                this.f37435b = null;
                this.f37434a = false;
            }
        }
    }

    @Override // com.google.android.gms.common.internal.c.a
    public final void b(int i10) {
        com.google.android.gms.common.internal.r.e("MeasurementServiceConnection.onConnectionSuspended");
        m4 m4Var = this.f37436c;
        m4Var.zzj().f37410v.a("Service connection suspended");
        m4Var.zzl().r(new eb.q(this, 2));
    }

    @Override // com.google.android.gms.common.internal.c.b
    public final void c(@NonNull fb.b bVar) {
        com.google.android.gms.common.internal.r.e("MeasurementServiceConnection.onConnectionFailed");
        w0 w0Var = ((d2) this.f37436c.f15764b).f36894q;
        if (w0Var == null || !w0Var.f37446c) {
            w0Var = null;
        }
        if (w0Var != null) {
            w0Var.f37407r.b("Service connection failed", bVar);
        }
        synchronized (this) {
            this.f37434a = false;
            this.f37435b = null;
        }
        this.f37436c.zzl().r(new eb.p(this, 2));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Object n0Var;
        com.google.android.gms.common.internal.r.e("MeasurementServiceConnection.onServiceConnected");
        synchronized (this) {
            if (iBinder == null) {
                this.f37434a = false;
                this.f37436c.zzj().f37404i.a("Service connected with null binder");
                return;
            }
            Object obj = null;
            try {
                String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                    if (queryLocalInterface instanceof m0) {
                        n0Var = (m0) queryLocalInterface;
                    } else {
                        n0Var = new n0(iBinder);
                    }
                    obj = n0Var;
                    this.f37436c.zzj().f37411w.a("Bound to IMeasurementService interface");
                } else {
                    this.f37436c.zzj().f37404i.b("Got binder with a wrong descriptor", interfaceDescriptor);
                }
            } catch (RemoteException unused) {
                this.f37436c.zzj().f37404i.a("Service connect failed to get IMeasurementService");
            }
            if (obj == null) {
                this.f37434a = false;
                try {
                    lb.a.b().c(this.f37436c.zza(), this.f37436c.f37144d);
                } catch (IllegalArgumentException unused2) {
                }
            } else {
                this.f37436c.zzl().r(new i2(1, this, obj));
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        com.google.android.gms.common.internal.r.e("MeasurementServiceConnection.onServiceDisconnected");
        m4 m4Var = this.f37436c;
        m4Var.zzj().f37410v.a("Service disconnected");
        m4Var.zzl().r(new j2(this, componentName, 4));
    }
}
