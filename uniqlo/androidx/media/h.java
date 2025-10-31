package androidx.media;

import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import androidx.media.MediaBrowserServiceCompat;

/* compiled from: MediaBrowserServiceCompat.java */
/* loaded from: classes.dex */
public final class h implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediaBrowserServiceCompat.i f3855a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f3856b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d.b f3857c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MediaBrowserServiceCompat.h f3858d;

    public h(MediaBrowserServiceCompat.h hVar, MediaBrowserServiceCompat.j jVar, String str, Bundle bundle, d.b bVar) {
        this.f3858d = hVar;
        this.f3855a = jVar;
        this.f3856b = str;
        this.f3857c = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IBinder a10 = ((MediaBrowserServiceCompat.j) this.f3855a).a();
        MediaBrowserServiceCompat.h hVar = this.f3858d;
        if (MediaBrowserServiceCompat.this.f3803d.getOrDefault(a10, null) == null) {
            Log.w("MBServiceCompat", "search for callback that isn't registered query=" + this.f3856b);
        } else {
            MediaBrowserServiceCompat.this.getClass();
            this.f3857c.b(-1, null);
        }
    }
}
