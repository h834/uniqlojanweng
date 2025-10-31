package androidx.media;

import androidx.media.MediaBrowserServiceCompat;

/* compiled from: MediaBrowserServiceCompat.java */
/* loaded from: classes.dex */
public final class b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediaBrowserServiceCompat.i f3833a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaBrowserServiceCompat.h f3834b;

    public b(MediaBrowserServiceCompat.h hVar, MediaBrowserServiceCompat.j jVar) {
        this.f3834b = hVar;
        this.f3833a = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaBrowserServiceCompat.b remove = MediaBrowserServiceCompat.this.f3803d.remove(((MediaBrowserServiceCompat.j) this.f3833a).a());
        if (remove != null) {
            ((MediaBrowserServiceCompat.j) remove.f3810d).a().unlinkToDeath(remove, 0);
        }
    }
}
