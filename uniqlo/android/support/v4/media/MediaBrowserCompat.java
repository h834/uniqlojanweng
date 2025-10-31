package android.support.v4.media;

import android.content.ComponentName;
import android.content.Context;
import android.media.MediaDescription;
import android.media.browse.MediaBrowser;
import android.media.session.MediaSession;
import android.os.BadParcelableException;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.os.RemoteException;
import android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.b;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import androidx.annotation.NonNull;
import androidx.media.session.MediaButtonReceiver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class MediaBrowserCompat {

    /* renamed from: b, reason: collision with root package name */
    public static final boolean f1943b = Log.isLoggable("MediaBrowserCompat", 3);

    /* renamed from: a, reason: collision with root package name */
    public final f f1944a;

    /* loaded from: classes.dex */
    public static class ItemReceiver extends d.b {
        @Override // d.b
        public final void a(int i10, Bundle bundle) {
            if (bundle != null) {
                bundle = MediaSessionCompat.b(bundle);
            }
            if (i10 == 0) {
                if (bundle != null) {
                    if (bundle.containsKey("media_item")) {
                        Parcelable parcelable = bundle.getParcelable("media_item");
                        if (parcelable != null && !(parcelable instanceof MediaItem)) {
                            throw null;
                        }
                        throw null;
                    }
                    throw null;
                }
                throw null;
            }
            throw null;
        }
    }

    /* loaded from: classes.dex */
    public static class SearchResultReceiver extends d.b {
        @Override // d.b
        public final void a(int i10, Bundle bundle) {
            if (bundle != null) {
                bundle = MediaSessionCompat.b(bundle);
            }
            if (i10 == 0) {
                if (bundle != null) {
                    if (bundle.containsKey("search_results")) {
                        Parcelable[] parcelableArray = bundle.getParcelableArray("search_results");
                        parcelableArray.getClass();
                        ArrayList arrayList = new ArrayList(parcelableArray.length);
                        for (Parcelable parcelable : parcelableArray) {
                            arrayList.add((MediaItem) parcelable);
                        }
                        throw null;
                    }
                    throw null;
                }
                throw null;
            }
            throw null;
        }
    }

    /* loaded from: classes.dex */
    public static class a {
        public static MediaDescription a(MediaBrowser.MediaItem mediaItem) {
            return mediaItem.getDescription();
        }

        public static int b(MediaBrowser.MediaItem mediaItem) {
            return mediaItem.getFlags();
        }
    }

    /* loaded from: classes.dex */
    public static class b extends Handler {

        /* renamed from: a, reason: collision with root package name */
        public final WeakReference<g> f1947a;

        /* renamed from: b, reason: collision with root package name */
        public WeakReference<Messenger> f1948b;

        public b(g gVar) {
            this.f1947a = new WeakReference<>(gVar);
        }

        @Override // android.os.Handler
        public final void handleMessage(@NonNull Message message) {
            WeakReference<Messenger> weakReference = this.f1948b;
            if (weakReference != null && weakReference.get() != null) {
                WeakReference<g> weakReference2 = this.f1947a;
                if (weakReference2.get() != null) {
                    Bundle data = message.getData();
                    MediaSessionCompat.a(data);
                    g gVar = weakReference2.get();
                    Messenger messenger = this.f1948b.get();
                    try {
                        int i10 = message.what;
                        if (i10 != 1) {
                            if (i10 != 2) {
                                if (i10 != 3) {
                                    Log.w("MediaBrowserCompat", "Unhandled message: " + message + "\n  Client version: 1\n  Service version: " + message.arg1);
                                } else {
                                    Bundle bundle = data.getBundle("data_options");
                                    MediaSessionCompat.a(bundle);
                                    MediaSessionCompat.a(data.getBundle("data_notify_children_changed_options"));
                                    String string = data.getString("data_media_item_id");
                                    data.getParcelableArrayList("data_media_item_list");
                                    gVar.c(messenger, string, bundle);
                                }
                            } else {
                                gVar.a();
                            }
                        } else {
                            MediaSessionCompat.a(data.getBundle("data_root_hints"));
                            data.getString("data_media_item_id");
                            gVar.b();
                        }
                    } catch (BadParcelableException unused) {
                        Log.e("MediaBrowserCompat", "Could not unparcel the data.");
                        if (message.what == 1) {
                            gVar.a();
                        }
                    }
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a, reason: collision with root package name */
        public final a f1949a = new a();

        /* renamed from: b, reason: collision with root package name */
        public b f1950b;

        /* loaded from: classes.dex */
        public class a extends MediaBrowser.ConnectionCallback {
            public a() {
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public final void onConnected() {
                MediaSessionCompat.Token token;
                c cVar = c.this;
                b bVar = cVar.f1950b;
                MediaSessionCompat.Token token2 = null;
                if (bVar != null) {
                    d dVar = (d) bVar;
                    MediaBrowser mediaBrowser = dVar.f1953b;
                    try {
                        Bundle extras = mediaBrowser.getExtras();
                        if (extras != null) {
                            extras.getInt("extra_service_version", 0);
                            IBinder a10 = h0.d.a(extras, "extra_messenger");
                            if (a10 != null) {
                                dVar.f1957f = new h(a10, dVar.f1954c);
                                b bVar2 = dVar.f1955d;
                                Messenger messenger = new Messenger(bVar2);
                                dVar.f1958g = messenger;
                                bVar2.getClass();
                                bVar2.f1948b = new WeakReference<>(messenger);
                                try {
                                    h hVar = dVar.f1957f;
                                    Context context = dVar.f1952a;
                                    Messenger messenger2 = dVar.f1958g;
                                    hVar.getClass();
                                    Bundle bundle = new Bundle();
                                    bundle.putString("data_package_name", context.getPackageName());
                                    bundle.putInt("data_calling_pid", Process.myPid());
                                    bundle.putBundle("data_root_hints", hVar.f1960b);
                                    hVar.a(6, bundle, messenger2);
                                } catch (RemoteException unused) {
                                    Log.i("MediaBrowserCompat", "Remote error registering client messenger.");
                                }
                            }
                            android.support.v4.media.session.b b9 = b.a.b(h0.d.a(extras, "extra_session_binder"));
                            if (b9 != null) {
                                MediaSession.Token sessionToken = mediaBrowser.getSessionToken();
                                if (sessionToken != null) {
                                    token = new MediaSessionCompat.Token(sessionToken, b9);
                                } else {
                                    token = null;
                                }
                                dVar.h = token;
                            }
                        }
                    } catch (IllegalStateException e10) {
                        Log.e("MediaBrowserCompat", "Unexpected IllegalStateException", e10);
                    }
                }
                MediaButtonReceiver.a aVar = (MediaButtonReceiver.a) cVar;
                f fVar = aVar.f3867f.f1944a;
                if (fVar.h == null) {
                    MediaSession.Token sessionToken2 = fVar.f1953b.getSessionToken();
                    if (sessionToken2 != null) {
                        token2 = new MediaSessionCompat.Token(sessionToken2, null);
                    }
                    fVar.h = token2;
                }
                MediaSessionCompat.Token token3 = fVar.h;
                new ConcurrentHashMap();
                if (token3 != null) {
                    MediaControllerCompat$MediaControllerImplApi21 mediaControllerCompat$MediaControllerImplApi21 = new MediaControllerCompat$MediaControllerImplApi21(aVar.f3864c, token3);
                    KeyEvent keyEvent = (KeyEvent) aVar.f3865d.getParcelableExtra("android.intent.extra.KEY_EVENT");
                    if (keyEvent != null) {
                        mediaControllerCompat$MediaControllerImplApi21.f1977a.dispatchMediaButtonEvent(keyEvent);
                        aVar.a();
                        return;
                    }
                    throw new IllegalArgumentException("KeyEvent may not be null");
                }
                throw new IllegalArgumentException("sessionToken must not be null");
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public final void onConnectionFailed() {
                c cVar = c.this;
                b bVar = cVar.f1950b;
                if (bVar != null) {
                    bVar.getClass();
                }
                ((MediaButtonReceiver.a) cVar).a();
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public final void onConnectionSuspended() {
                c cVar = c.this;
                b bVar = cVar.f1950b;
                if (bVar != null) {
                    d dVar = (d) bVar;
                    dVar.f1957f = null;
                    dVar.f1958g = null;
                    dVar.h = null;
                    b bVar2 = dVar.f1955d;
                    bVar2.getClass();
                    bVar2.f1948b = new WeakReference<>(null);
                }
                ((MediaButtonReceiver.a) cVar).a();
            }
        }

        /* loaded from: classes.dex */
        public interface b {
        }
    }

    /* loaded from: classes.dex */
    public static class e extends d {
        public e(Context context, ComponentName componentName, MediaButtonReceiver.a aVar) {
            super(context, componentName, aVar);
        }
    }

    /* loaded from: classes.dex */
    public static class f extends e {
        public f(Context context, ComponentName componentName, MediaButtonReceiver.a aVar) {
            super(context, componentName, aVar);
        }
    }

    /* loaded from: classes.dex */
    public interface g {
        void a();

        void b();

        void c(Messenger messenger, String str, Bundle bundle);
    }

    /* loaded from: classes.dex */
    public static class h {

        /* renamed from: a, reason: collision with root package name */
        public final Messenger f1959a;

        /* renamed from: b, reason: collision with root package name */
        public final Bundle f1960b;

        public h(IBinder iBinder, Bundle bundle) {
            this.f1959a = new Messenger(iBinder);
            this.f1960b = bundle;
        }

        public final void a(int i10, Bundle bundle, Messenger messenger) {
            Message obtain = Message.obtain();
            obtain.what = i10;
            obtain.arg1 = 1;
            obtain.setData(bundle);
            obtain.replyTo = messenger;
            this.f1959a.send(obtain);
        }
    }

    /* loaded from: classes.dex */
    public static class i {

        /* renamed from: a, reason: collision with root package name */
        public final ArrayList f1961a = new ArrayList();

        /* renamed from: b, reason: collision with root package name */
        public final ArrayList f1962b = new ArrayList();
    }

    /* loaded from: classes.dex */
    public static abstract class j {

        /* loaded from: classes.dex */
        public class a extends MediaBrowser.SubscriptionCallback {
            public a() {
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public final void onChildrenLoaded(@NonNull String str, List<MediaBrowser.MediaItem> list) {
                j.this.getClass();
                MediaItem.a(list);
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public final void onError(@NonNull String str) {
                j.this.getClass();
            }
        }

        /* loaded from: classes.dex */
        public class b extends a {
            public b() {
                super();
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public final void onChildrenLoaded(@NonNull String str, @NonNull List<MediaBrowser.MediaItem> list, @NonNull Bundle bundle) {
                MediaSessionCompat.a(bundle);
                MediaItem.a(list);
                j.this.getClass();
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public final void onError(@NonNull String str, @NonNull Bundle bundle) {
                MediaSessionCompat.a(bundle);
                j.this.getClass();
            }
        }

        public j() {
            new Binder();
            new b();
        }
    }

    public MediaBrowserCompat(Context context, ComponentName componentName, MediaButtonReceiver.a aVar) {
        this.f1944a = new f(context, componentName, aVar);
    }

    /* loaded from: classes.dex */
    public static class MediaItem implements Parcelable {
        public static final Parcelable.Creator<MediaItem> CREATOR = new a();

        /* renamed from: a, reason: collision with root package name */
        public final int f1945a;

        /* renamed from: b, reason: collision with root package name */
        public final MediaDescriptionCompat f1946b;

        /* loaded from: classes.dex */
        public class a implements Parcelable.Creator<MediaItem> {
            @Override // android.os.Parcelable.Creator
            public final MediaItem createFromParcel(Parcel parcel) {
                return new MediaItem(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final MediaItem[] newArray(int i10) {
                return new MediaItem[i10];
            }
        }

        public MediaItem(@NonNull MediaDescriptionCompat mediaDescriptionCompat, int i10) {
            if (mediaDescriptionCompat != null) {
                if (!TextUtils.isEmpty(mediaDescriptionCompat.f1965a)) {
                    this.f1945a = i10;
                    this.f1946b = mediaDescriptionCompat;
                    return;
                }
                throw new IllegalArgumentException("description must have a non-empty media id");
            }
            throw new IllegalArgumentException("description cannot be null");
        }

        public static void a(List list) {
            MediaItem mediaItem;
            if (list != null) {
                ArrayList arrayList = new ArrayList(list.size());
                for (Object obj : list) {
                    if (obj != null) {
                        MediaBrowser.MediaItem mediaItem2 = (MediaBrowser.MediaItem) obj;
                        mediaItem = new MediaItem(MediaDescriptionCompat.a(a.a(mediaItem2)), a.b(mediaItem2));
                    } else {
                        mediaItem = null;
                    }
                    arrayList.add(mediaItem);
                }
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @NonNull
        public final String toString() {
            return "MediaItem{mFlags=" + this.f1945a + ", mDescription=" + this.f1946b + '}';
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f1945a);
            this.f1946b.writeToParcel(parcel, i10);
        }

        public MediaItem(Parcel parcel) {
            this.f1945a = parcel.readInt();
            this.f1946b = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
        }
    }

    /* loaded from: classes.dex */
    public static class d implements g, c.b {

        /* renamed from: a, reason: collision with root package name */
        public final Context f1952a;

        /* renamed from: b, reason: collision with root package name */
        public final MediaBrowser f1953b;

        /* renamed from: c, reason: collision with root package name */
        public final Bundle f1954c;

        /* renamed from: d, reason: collision with root package name */
        public final b f1955d = new b(this);

        /* renamed from: e, reason: collision with root package name */
        public final w.b<String, i> f1956e = new w.b<>();

        /* renamed from: f, reason: collision with root package name */
        public h f1957f;

        /* renamed from: g, reason: collision with root package name */
        public Messenger f1958g;
        public MediaSessionCompat.Token h;

        public d(Context context, ComponentName componentName, MediaButtonReceiver.a aVar) {
            this.f1952a = context;
            Bundle bundle = new Bundle();
            this.f1954c = bundle;
            bundle.putInt("extra_client_version", 1);
            bundle.putInt("extra_calling_pid", Process.myPid());
            aVar.f1950b = this;
            this.f1953b = new MediaBrowser(context, componentName, aVar.f1949a, bundle);
        }

        @Override // android.support.v4.media.MediaBrowserCompat.g
        public final void c(Messenger messenger, String str, Bundle bundle) {
            if (this.f1958g != messenger) {
                return;
            }
            i orDefault = this.f1956e.getOrDefault(str, null);
            if (orDefault == null) {
                if (MediaBrowserCompat.f1943b) {
                    Log.d("MediaBrowserCompat", "onLoadChildren for id that isn't subscribed id=" + str);
                    return;
                }
                return;
            }
            int i10 = 0;
            while (true) {
                ArrayList arrayList = orDefault.f1962b;
                if (i10 < arrayList.size()) {
                    if (nd.d.a((Bundle) arrayList.get(i10), bundle)) {
                        return;
                    }
                    i10++;
                } else {
                    return;
                }
            }
        }

        @Override // android.support.v4.media.MediaBrowserCompat.g
        public final void a() {
        }

        @Override // android.support.v4.media.MediaBrowserCompat.g
        public final void b() {
        }
    }

    /* loaded from: classes.dex */
    public static class CustomActionResultReceiver extends d.b {
        @Override // d.b
        public final void a(int i10, Bundle bundle) {
        }
    }
}
