package td;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* compiled from: com.google.android.play:review@@2.0.1 */
/* loaded from: classes2.dex */
public final class p implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31665a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f31666b;

    public /* synthetic */ p(int i10, Object obj) {
        this.f31665a = i10;
        this.f31666b = obj;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        int i10 = this.f31665a;
        Object obj = this.f31666b;
        switch (i10) {
            case 0:
                q qVar = (q) obj;
                qVar.f31669b.a("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                qVar.a().post(new n(this, iBinder));
                return;
            default:
                vd.d dVar = (vd.d) obj;
                dVar.f33354b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                dVar.a().post(new vd.b(this, iBinder));
                return;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        int i10 = this.f31665a;
        Object obj = this.f31666b;
        switch (i10) {
            case 0:
                q qVar = (q) obj;
                qVar.f31669b.a("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                qVar.a().post(new o(this));
                return;
            default:
                vd.d dVar = (vd.d) obj;
                dVar.f33354b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                dVar.a().post(new vd.c(this));
                return;
        }
    }
}
