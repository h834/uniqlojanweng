package eb;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.Process;
import android.os.RemoteException;
import android.util.Log;
import java.util.concurrent.TimeUnit;
import yb.i3;

/* compiled from: com.google.android.gms:play-services-cloud-messaging@@17.2.0 */
/* loaded from: classes.dex */
public final /* synthetic */ class o implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12739a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f12740b;

    public /* synthetic */ o(Object obj, int i10) {
        this.f12739a = i10;
        this.f12740b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12739a) {
            case 0:
                break;
            case 1:
            default:
                ((i3) this.f12740b).K();
                return;
            case 2:
                Process.setThreadPriority(0);
                ((Runnable) this.f12740b).run();
                return;
        }
        while (true) {
            s sVar = (s) this.f12740b;
            synchronized (sVar) {
                if (sVar.f12746a == 2) {
                    if (sVar.f12749d.isEmpty()) {
                        sVar.c();
                        return;
                    }
                    v vVar = (v) sVar.f12749d.poll();
                    sVar.f12750e.put(vVar.f12754a, vVar);
                    sVar.f12751f.f12760b.schedule(new n(1, sVar, vVar), 30L, TimeUnit.SECONDS);
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(vVar)));
                    }
                    x xVar = sVar.f12751f;
                    Messenger messenger = sVar.f12747b;
                    int i10 = vVar.f12756c;
                    Context context = xVar.f12759a;
                    Message obtain = Message.obtain();
                    obtain.what = i10;
                    obtain.arg1 = vVar.f12754a;
                    obtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", vVar.b());
                    bundle.putString("pkg", context.getPackageName());
                    bundle.putBundle("data", vVar.f12757d);
                    obtain.setData(bundle);
                    try {
                        t tVar = sVar.f12748c;
                        Messenger messenger2 = tVar.f12752a;
                        if (messenger2 != null) {
                            messenger2.send(obtain);
                        } else {
                            i iVar = tVar.f12753b;
                            if (iVar != null) {
                                Messenger messenger3 = iVar.f12724a;
                                messenger3.getClass();
                                messenger3.send(obtain);
                            } else {
                                throw new IllegalStateException("Both messengers are null");
                            }
                        }
                    } catch (RemoteException e10) {
                        sVar.a(2, e10.getMessage());
                    }
                } else {
                    return;
                }
            }
        }
    }

    public o(Runnable runnable) {
        this.f12739a = 2;
        this.f12740b = runnable;
    }
}
