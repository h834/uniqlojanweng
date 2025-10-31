package androidx.media;

import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import androidx.media.MediaBrowserServiceCompat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: MediaBrowserServiceCompat.java */
/* loaded from: classes.dex */
public final class c implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediaBrowserServiceCompat.i f3835a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f3836b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ IBinder f3837c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f3838d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaBrowserServiceCompat.h f3839e;

    public c(MediaBrowserServiceCompat.h hVar, MediaBrowserServiceCompat.j jVar, String str, IBinder iBinder, Bundle bundle) {
        this.f3839e = hVar;
        this.f3835a = jVar;
        this.f3836b = str;
        this.f3837c = iBinder;
        this.f3838d = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IBinder a10 = ((MediaBrowserServiceCompat.j) this.f3835a).a();
        MediaBrowserServiceCompat.h hVar = this.f3839e;
        MediaBrowserServiceCompat.b orDefault = MediaBrowserServiceCompat.this.f3803d.getOrDefault(a10, null);
        String str = this.f3836b;
        if (orDefault == null) {
            Log.w("MBServiceCompat", "addSubscription for callback that isn't registered id=" + str);
            return;
        }
        MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
        mediaBrowserServiceCompat.getClass();
        HashMap<String, List<u0.c<IBinder, Bundle>>> hashMap = orDefault.f3811e;
        List<u0.c<IBinder, Bundle>> list = hashMap.get(str);
        if (list == null) {
            list = new ArrayList<>();
        }
        Iterator<u0.c<IBinder, Bundle>> it = list.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            Bundle bundle = this.f3838d;
            IBinder iBinder = this.f3837c;
            if (hasNext) {
                u0.c<IBinder, Bundle> next = it.next();
                if (iBinder == next.f31955a && nd.d.a(bundle, next.f31956b)) {
                    return;
                }
            } else {
                list.add(new u0.c<>(iBinder, bundle));
                hashMap.put(str, list);
                if (bundle == null) {
                    mediaBrowserServiceCompat.b();
                } else {
                    mediaBrowserServiceCompat.b();
                }
                throw new IllegalStateException("onLoadChildren must call detach() or sendResult() before returning for package=" + orDefault.f3807a + " id=" + str);
            }
        }
    }
}
