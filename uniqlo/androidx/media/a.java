package androidx.media;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import androidx.media.MediaBrowserServiceCompat;

/* compiled from: MediaBrowserServiceCompat.java */
/* loaded from: classes.dex */
public final class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediaBrowserServiceCompat.i f3828a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f3829b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f3830c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3831d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaBrowserServiceCompat.h f3832e;

    public a(int i10, int i11, Bundle bundle, MediaBrowserServiceCompat.h hVar, MediaBrowserServiceCompat.j jVar, String str) {
        this.f3832e = hVar;
        this.f3828a = jVar;
        this.f3829b = str;
        this.f3830c = i10;
        this.f3831d = i11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaBrowserServiceCompat.i iVar = this.f3828a;
        IBinder a10 = ((MediaBrowserServiceCompat.j) iVar).a();
        MediaBrowserServiceCompat.h hVar = this.f3832e;
        MediaBrowserServiceCompat.this.f3803d.remove(a10);
        MediaBrowserServiceCompat.b bVar = new MediaBrowserServiceCompat.b(this.f3829b, this.f3830c, this.f3831d, this.f3828a);
        MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
        mediaBrowserServiceCompat.getClass();
        bVar.f3812f = mediaBrowserServiceCompat.a();
        mediaBrowserServiceCompat.getClass();
        MediaBrowserServiceCompat.a aVar = bVar.f3812f;
        String str = this.f3829b;
        if (aVar == null) {
            StringBuilder o10 = a0.f.o("No root for client ", str, " from service ");
            o10.append(a.class.getName());
            Log.i("MBServiceCompat", o10.toString());
            try {
                MediaBrowserServiceCompat.j jVar = (MediaBrowserServiceCompat.j) iVar;
                jVar.getClass();
                Message obtain = Message.obtain();
                obtain.what = 2;
                obtain.arg1 = 2;
                obtain.setData(null);
                jVar.f3826a.send(obtain);
                return;
            } catch (RemoteException unused) {
                Log.w("MBServiceCompat", "Calling onConnectFailed() failed. Ignoring. pkg=" + str);
                return;
            }
        }
        try {
            mediaBrowserServiceCompat.f3803d.put(a10, bVar);
            a10.linkToDeath(bVar, 0);
            mediaBrowserServiceCompat.getClass();
        } catch (RemoteException unused2) {
            Log.w("MBServiceCompat", "Calling onConnect() failed. Dropping client. pkg=" + str);
            mediaBrowserServiceCompat.f3803d.remove(a10);
        }
    }
}
