package androidx.media;

import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import androidx.media.MediaBrowserServiceCompat;

/* compiled from: MediaBrowserServiceCompat.java */
/* loaded from: classes.dex */
public final class i implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediaBrowserServiceCompat.i f3859a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f3860b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Bundle f3861c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d.b f3862d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaBrowserServiceCompat.h f3863e;

    public i(MediaBrowserServiceCompat.h hVar, MediaBrowserServiceCompat.j jVar, String str, Bundle bundle, d.b bVar) {
        this.f3863e = hVar;
        this.f3859a = jVar;
        this.f3860b = str;
        this.f3861c = bundle;
        this.f3862d = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IBinder a10 = ((MediaBrowserServiceCompat.j) this.f3859a).a();
        MediaBrowserServiceCompat.h hVar = this.f3863e;
        if (MediaBrowserServiceCompat.this.f3803d.getOrDefault(a10, null) == null) {
            Log.w("MBServiceCompat", "sendCustomAction for callback that isn't registered action=" + this.f3860b + ", extras=" + this.f3861c);
            return;
        }
        MediaBrowserServiceCompat.this.getClass();
        this.f3862d.b(-1, null);
    }
}
