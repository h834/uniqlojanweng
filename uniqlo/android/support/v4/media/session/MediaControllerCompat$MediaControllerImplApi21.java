package android.support.v4.media.session;

import android.content.Context;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.b;
import android.support.v4.media.session.c;
import android.util.Log;
import androidx.versionedparcelable.ParcelImpl;
import h0.d;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class MediaControllerCompat$MediaControllerImplApi21 {

    /* renamed from: a, reason: collision with root package name */
    public final MediaController f1977a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f1978b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f1979c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public final HashMap<c, a> f1980d = new HashMap<>();

    /* renamed from: e, reason: collision with root package name */
    public final MediaSessionCompat.Token f1981e;

    /* loaded from: classes.dex */
    public static class ExtraBinderRequestResultReceiver extends ResultReceiver {

        /* renamed from: a, reason: collision with root package name */
        public final WeakReference<MediaControllerCompat$MediaControllerImplApi21> f1982a;

        public ExtraBinderRequestResultReceiver(MediaControllerCompat$MediaControllerImplApi21 mediaControllerCompat$MediaControllerImplApi21) {
            super(null);
            this.f1982a = new WeakReference<>(mediaControllerCompat$MediaControllerImplApi21);
        }

        @Override // android.os.ResultReceiver
        public final void onReceiveResult(int i10, Bundle bundle) {
            MediaControllerCompat$MediaControllerImplApi21 mediaControllerCompat$MediaControllerImplApi21 = this.f1982a.get();
            if (mediaControllerCompat$MediaControllerImplApi21 != null && bundle != null) {
                synchronized (mediaControllerCompat$MediaControllerImplApi21.f1978b) {
                    MediaSessionCompat.Token token = mediaControllerCompat$MediaControllerImplApi21.f1981e;
                    b b9 = b.a.b(d.a(bundle, "android.support.v4.media.session.EXTRA_BINDER"));
                    synchronized (token.f1986a) {
                        token.f1988c = b9;
                    }
                    MediaSessionCompat.Token token2 = mediaControllerCompat$MediaControllerImplApi21.f1981e;
                    a5.c cVar = null;
                    try {
                        Bundle bundle2 = (Bundle) bundle.getParcelable("android.support.v4.media.session.SESSION_TOKEN2");
                        if (bundle2 != null) {
                            bundle2.setClassLoader(a5.a.class.getClassLoader());
                            Parcelable parcelable = bundle2.getParcelable("a");
                            if (parcelable instanceof ParcelImpl) {
                                cVar = ((ParcelImpl) parcelable).f5865a;
                            } else {
                                throw new IllegalArgumentException("Invalid parcel");
                            }
                        }
                    } catch (RuntimeException unused) {
                    }
                    synchronized (token2.f1986a) {
                        token2.f1989d = cVar;
                    }
                    mediaControllerCompat$MediaControllerImplApi21.a();
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public static class a extends c.b {
        public a(c cVar) {
            super(cVar);
        }

        @Override // android.support.v4.media.session.a
        public final void B() {
            throw new AssertionError();
        }

        @Override // android.support.v4.media.session.a
        public final void L() {
            throw new AssertionError();
        }

        @Override // android.support.v4.media.session.a
        public final void O() {
            throw new AssertionError();
        }

        @Override // android.support.v4.media.session.a
        public final void Y(ParcelableVolumeInfo parcelableVolumeInfo) {
            throw new AssertionError();
        }

        @Override // android.support.v4.media.session.a
        public final void k() {
            throw new AssertionError();
        }

        @Override // android.support.v4.media.session.a
        public final void s() {
            throw new AssertionError();
        }
    }

    public MediaControllerCompat$MediaControllerImplApi21(Context context, MediaSessionCompat.Token token) {
        b bVar;
        this.f1981e = token;
        MediaController mediaController = new MediaController(context, (MediaSession.Token) token.f1987b);
        this.f1977a = mediaController;
        synchronized (token.f1986a) {
            bVar = token.f1988c;
        }
        if (bVar == null) {
            mediaController.sendCommand("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, new ExtraBinderRequestResultReceiver(this));
        }
    }

    public final void a() {
        b bVar;
        b bVar2;
        MediaSessionCompat.Token token = this.f1981e;
        synchronized (token.f1986a) {
            bVar = token.f1988c;
        }
        if (bVar == null) {
            return;
        }
        ArrayList arrayList = this.f1979c;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            a aVar = new a(cVar);
            this.f1980d.put(cVar, aVar);
            cVar.f2012a = aVar;
            try {
                synchronized (token.f1986a) {
                    bVar2 = token.f1988c;
                }
                bVar2.v(aVar);
            } catch (RemoteException e10) {
                Log.e("MediaControllerCompat", "Dead object in registerCallback.", e10);
            }
        }
        arrayList.clear();
    }
}
