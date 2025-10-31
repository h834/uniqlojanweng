package eb;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.cloudmessaging.zzt;
import com.google.android.gms.internal.cloudmessaging.zzf;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/* compiled from: com.google.android.gms:play-services-cloud-messaging@@17.2.0 */
/* loaded from: classes.dex */
public final class s implements ServiceConnection {

    /* renamed from: c, reason: collision with root package name */
    public t f12748c;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x f12751f;

    /* renamed from: a, reason: collision with root package name */
    public int f12746a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final Messenger f12747b = new Messenger(new zzf(Looper.getMainLooper(), new Handler.Callback() { // from class: eb.r
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            int i10 = message.arg1;
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Received response to request: " + i10);
            }
            s sVar = s.this;
            synchronized (sVar) {
                v vVar = (v) sVar.f12750e.get(i10);
                if (vVar == null) {
                    Log.w("MessengerIpcClient", "Received response for unknown request: " + i10);
                    return true;
                }
                sVar.f12750e.remove(i10);
                sVar.c();
                Bundle data = message.getData();
                if (data.getBoolean("unsupported", false)) {
                    vVar.c(new zzt("Not supported by GmsCore", null));
                    return true;
                }
                vVar.a(data);
                return true;
            }
        }
    }));

    /* renamed from: d, reason: collision with root package name */
    public final ArrayDeque f12749d = new ArrayDeque();

    /* renamed from: e, reason: collision with root package name */
    public final SparseArray f12750e = new SparseArray();

    public /* synthetic */ s(x xVar) {
        this.f12751f = xVar;
    }

    public final synchronized void a(int i10, String str) {
        b(i10, str, null);
    }

    public final synchronized void b(int i10, String str, SecurityException securityException) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Disconnected: ".concat(String.valueOf(str)));
        }
        int i11 = this.f12746a;
        if (i11 != 0) {
            if (i11 != 1 && i11 != 2) {
                if (i11 != 3) {
                    return;
                }
                this.f12746a = 4;
                return;
            }
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Unbinding service");
            }
            this.f12746a = 4;
            lb.a.b().c(this.f12751f.f12759a, this);
            zzt zztVar = new zzt(str, securityException);
            Iterator it = this.f12749d.iterator();
            while (it.hasNext()) {
                ((v) it.next()).c(zztVar);
            }
            this.f12749d.clear();
            for (int i12 = 0; i12 < this.f12750e.size(); i12++) {
                ((v) this.f12750e.valueAt(i12)).c(zztVar);
            }
            this.f12750e.clear();
            return;
        }
        throw new IllegalStateException();
    }

    public final synchronized void c() {
        if (this.f12746a == 2 && this.f12749d.isEmpty() && this.f12750e.size() == 0) {
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Finished handling requests, unbinding");
            }
            this.f12746a = 3;
            lb.a.b().c(this.f12751f.f12759a, this);
        }
    }

    public final synchronized boolean d(v vVar) {
        boolean z10;
        int i10 = this.f12746a;
        int i11 = 0;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    return false;
                }
                this.f12749d.add(vVar);
                this.f12751f.f12760b.execute(new o(this, 0));
                return true;
            }
            this.f12749d.add(vVar);
            return true;
        }
        this.f12749d.add(vVar);
        if (this.f12746a == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Starting bind to GmsCore");
            }
            this.f12746a = 1;
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            try {
                if (!lb.a.b().a(this.f12751f.f12759a, intent, this, 1)) {
                    a(0, "Unable to bind to service");
                } else {
                    this.f12751f.f12760b.schedule(new p(this, i11), 30L, TimeUnit.SECONDS);
                }
            } catch (SecurityException e10) {
                b(0, "Unable to bind to service", e10);
            }
            return true;
        }
        throw new IllegalStateException();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service connected");
        }
        this.f12751f.f12760b.execute(new n(0, this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service disconnected");
        }
        this.f12751f.f12760b.execute(new q(this, 0));
    }
}
