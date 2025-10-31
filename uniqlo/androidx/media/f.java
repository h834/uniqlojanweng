package androidx.media;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import androidx.media.MediaBrowserServiceCompat;
import java.util.Iterator;

/* compiled from: MediaBrowserServiceCompat.java */
/* loaded from: classes.dex */
public final class f implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediaBrowserServiceCompat.i f3848a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f3849b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f3850c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3851d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaBrowserServiceCompat.h f3852e;

    public f(int i10, int i11, Bundle bundle, MediaBrowserServiceCompat.h hVar, MediaBrowserServiceCompat.j jVar, String str) {
        this.f3852e = hVar;
        this.f3848a = jVar;
        this.f3849b = i10;
        this.f3850c = str;
        this.f3851d = i11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaBrowserServiceCompat.b bVar;
        IBinder a10 = ((MediaBrowserServiceCompat.j) this.f3848a).a();
        MediaBrowserServiceCompat.h hVar = this.f3852e;
        MediaBrowserServiceCompat.this.f3803d.remove(a10);
        MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
        Iterator<MediaBrowserServiceCompat.b> it = mediaBrowserServiceCompat.f3802c.iterator();
        while (true) {
            bVar = null;
            if (!it.hasNext()) {
                break;
            }
            MediaBrowserServiceCompat.b next = it.next();
            if (next.f3809c == this.f3849b) {
                if (TextUtils.isEmpty(this.f3850c) || this.f3851d <= 0) {
                    bVar = new MediaBrowserServiceCompat.b(next.f3807a, next.f3808b, next.f3809c, this.f3848a);
                }
                it.remove();
            }
        }
        if (bVar == null) {
            bVar = new MediaBrowserServiceCompat.b(this.f3850c, this.f3851d, this.f3849b, this.f3848a);
        }
        mediaBrowserServiceCompat.f3803d.put(a10, bVar);
        try {
            a10.linkToDeath(bVar, 0);
        } catch (RemoteException unused) {
            Log.w("MBServiceCompat", "IBinder is already dead.");
        }
    }
}
