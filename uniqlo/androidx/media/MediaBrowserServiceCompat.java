package androidx.media;

import android.app.Service;
import android.content.Intent;
import android.media.browse.MediaBrowser;
import android.media.session.MediaSessionManager;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.service.media.MediaBrowserService;
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public abstract class MediaBrowserServiceCompat extends Service {

    /* renamed from: a, reason: collision with root package name */
    public f f3800a;

    /* renamed from: b, reason: collision with root package name */
    public final b f3801b = new b("android.media.session.MediaController", -1, -1, null);

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList<b> f3802c = new ArrayList<>();

    /* renamed from: d, reason: collision with root package name */
    public final w.b<IBinder, b> f3803d = new w.b<>();

    /* renamed from: e, reason: collision with root package name */
    public final k f3804e = new k(this);

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final String f3805a;

        /* renamed from: b, reason: collision with root package name */
        public final Bundle f3806b;

        public a(Bundle bundle, @NonNull String str) {
            if (str != null) {
                this.f3805a = str;
                this.f3806b = bundle;
                return;
            }
            throw new IllegalArgumentException("The root id in BrowserRoot cannot be null. Use null for BrowserRoot instead");
        }
    }

    /* loaded from: classes.dex */
    public class b implements IBinder.DeathRecipient {

        /* renamed from: a, reason: collision with root package name */
        public final String f3807a;

        /* renamed from: b, reason: collision with root package name */
        public final int f3808b;

        /* renamed from: c, reason: collision with root package name */
        public final int f3809c;

        /* renamed from: d, reason: collision with root package name */
        public final i f3810d;

        /* renamed from: e, reason: collision with root package name */
        public final HashMap<String, List<u0.c<IBinder, Bundle>>> f3811e = new HashMap<>();

        /* renamed from: f, reason: collision with root package name */
        public a f3812f;

        /* loaded from: classes.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                b bVar = b.this;
                MediaBrowserServiceCompat.this.f3803d.remove(((j) bVar.f3810d).a());
            }
        }

        public b(String str, int i10, int i11, i iVar) {
            this.f3807a = str;
            this.f3808b = i10;
            this.f3809c = i11;
            if (str != null) {
                if (!TextUtils.isEmpty(str)) {
                    new MediaSessionManager.RemoteUserInfo(str, i10, i11);
                    this.f3810d = iVar;
                    return;
                }
                throw new IllegalArgumentException("packageName should be nonempty");
            }
            throw new NullPointerException("package shouldn't be null");
        }

        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            MediaBrowserServiceCompat.this.f3804e.post(new a());
        }
    }

    /* loaded from: classes.dex */
    public class c {

        /* renamed from: a, reason: collision with root package name */
        public final ArrayList f3815a = new ArrayList();

        /* renamed from: b, reason: collision with root package name */
        public a f3816b;

        /* renamed from: c, reason: collision with root package name */
        public Messenger f3817c;

        /* loaded from: classes.dex */
        public class a extends MediaBrowserService {
            public a(MediaBrowserServiceCompat mediaBrowserServiceCompat) {
                attachBaseContext(mediaBrowserServiceCompat);
            }

            @Override // android.service.media.MediaBrowserService
            public final MediaBrowserService.BrowserRoot onGetRoot(String str, int i10, Bundle bundle) {
                Bundle bundle2;
                Bundle bundle3;
                a aVar;
                MediaSessionCompat.a(bundle);
                if (bundle == null) {
                    bundle2 = null;
                } else {
                    bundle2 = new Bundle(bundle);
                }
                c cVar = c.this;
                MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
                int i11 = -1;
                if (bundle2 != null && bundle2.getInt("extra_client_version", 0) != 0) {
                    bundle2.remove("extra_client_version");
                    cVar.f3817c = new Messenger(mediaBrowserServiceCompat.f3804e);
                    bundle3 = new Bundle();
                    bundle3.putInt("extra_service_version", 2);
                    h0.d.b(bundle3, "extra_messenger", cVar.f3817c.getBinder());
                    cVar.f3815a.add(bundle3);
                    i11 = bundle2.getInt("extra_calling_pid", -1);
                    bundle2.remove("extra_calling_pid");
                } else {
                    bundle3 = null;
                }
                b bVar = new b(str, i11, i10, null);
                mediaBrowserServiceCompat.getClass();
                a a10 = mediaBrowserServiceCompat.a();
                if (a10 == null) {
                    aVar = null;
                } else {
                    if (cVar.f3817c != null) {
                        mediaBrowserServiceCompat.f3802c.add(bVar);
                    }
                    Bundle bundle4 = a10.f3806b;
                    if (bundle3 == null) {
                        bundle3 = bundle4;
                    } else if (bundle4 != null) {
                        bundle3.putAll(bundle4);
                    }
                    aVar = new a(bundle3, a10.f3805a);
                }
                if (aVar == null) {
                    return null;
                }
                return new MediaBrowserService.BrowserRoot(aVar.f3805a, aVar.f3806b);
            }

            @Override // android.service.media.MediaBrowserService
            public final void onLoadChildren(String str, MediaBrowserService.Result<List<MediaBrowser.MediaItem>> result) {
                c cVar = c.this;
                cVar.getClass();
                MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
                b bVar = mediaBrowserServiceCompat.f3801b;
                mediaBrowserServiceCompat.b();
            }
        }

        public c() {
        }
    }

    /* loaded from: classes.dex */
    public class d extends c {

        /* loaded from: classes.dex */
        public class a extends c.a {
            public a(MediaBrowserServiceCompat mediaBrowserServiceCompat) {
                super(mediaBrowserServiceCompat);
            }

            @Override // android.service.media.MediaBrowserService
            public final void onLoadItem(String str, MediaBrowserService.Result<MediaBrowser.MediaItem> result) {
                g gVar = new g(result);
                b bVar = MediaBrowserServiceCompat.this.f3801b;
                gVar.a(null);
            }
        }

        public d() {
            super();
        }
    }

    /* loaded from: classes.dex */
    public class e extends d {

        /* loaded from: classes.dex */
        public class a extends d.a {
            public a(MediaBrowserServiceCompat mediaBrowserServiceCompat) {
                super(mediaBrowserServiceCompat);
            }

            @Override // android.service.media.MediaBrowserService
            public final void onLoadChildren(String str, MediaBrowserService.Result<List<MediaBrowser.MediaItem>> result, Bundle bundle) {
                MediaSessionCompat.a(bundle);
                e eVar = e.this;
                MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
                b bVar = mediaBrowserServiceCompat.f3801b;
                mediaBrowserServiceCompat.b();
                MediaBrowserServiceCompat.this.getClass();
            }
        }

        public e() {
            super();
        }

        public final void a() {
            a aVar = new a(MediaBrowserServiceCompat.this);
            this.f3816b = aVar;
            aVar.onCreate();
        }
    }

    /* loaded from: classes.dex */
    public class f extends e {
        public f(MediaBrowserServiceCompat mediaBrowserServiceCompat) {
            super();
        }
    }

    /* loaded from: classes.dex */
    public static class g<T> {

        /* renamed from: a, reason: collision with root package name */
        public final MediaBrowserService.Result f3824a;

        public g(MediaBrowserService.Result result) {
            this.f3824a = result;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void a(T t7) {
            boolean z10 = t7 instanceof List;
            ArrayList arrayList = null;
            MediaBrowserService.Result result = this.f3824a;
            if (z10) {
                List<Parcel> list = (List) t7;
                if (list != null) {
                    arrayList = new ArrayList(list.size());
                    for (Parcel parcel : list) {
                        parcel.setDataPosition(0);
                        arrayList.add((MediaBrowser.MediaItem) MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel));
                        parcel.recycle();
                    }
                }
                result.sendResult(arrayList);
                return;
            }
            if (t7 instanceof Parcel) {
                Parcel parcel2 = (Parcel) t7;
                parcel2.setDataPosition(0);
                result.sendResult(MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel2));
                parcel2.recycle();
                return;
            }
            result.sendResult(null);
        }
    }

    /* loaded from: classes.dex */
    public class h {
        public h() {
        }
    }

    /* loaded from: classes.dex */
    public interface i {
    }

    /* loaded from: classes.dex */
    public static class j implements i {

        /* renamed from: a, reason: collision with root package name */
        public final Messenger f3826a;

        public j(Messenger messenger) {
            this.f3826a = messenger;
        }

        public final IBinder a() {
            return this.f3826a.getBinder();
        }
    }

    /* loaded from: classes.dex */
    public final class k extends Handler {

        /* renamed from: a, reason: collision with root package name */
        public final h f3827a;

        public k(MediaBrowserServiceCompat mediaBrowserServiceCompat) {
            this.f3827a = new h();
        }

        public final void a(Runnable runnable) {
            if (Thread.currentThread() == getLooper().getThread()) {
                runnable.run();
            } else {
                post(runnable);
            }
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Bundle data = message.getData();
            int i10 = message.what;
            h hVar = this.f3827a;
            switch (i10) {
                case 1:
                    Bundle bundle = data.getBundle("data_root_hints");
                    MediaSessionCompat.a(bundle);
                    String string = data.getString("data_package_name");
                    int i11 = data.getInt("data_calling_pid");
                    int i12 = data.getInt("data_calling_uid");
                    j jVar = new j(message.replyTo);
                    MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
                    boolean z10 = false;
                    if (string == null) {
                        mediaBrowserServiceCompat.getClass();
                    } else {
                        String[] packagesForUid = mediaBrowserServiceCompat.getPackageManager().getPackagesForUid(i12);
                        int length = packagesForUid.length;
                        int i13 = 0;
                        while (true) {
                            if (i13 < length) {
                                if (packagesForUid[i13].equals(string)) {
                                    z10 = true;
                                } else {
                                    i13++;
                                }
                            }
                        }
                    }
                    if (z10) {
                        mediaBrowserServiceCompat.f3804e.a(new androidx.media.a(i11, i12, bundle, hVar, jVar, string));
                        return;
                    }
                    throw new IllegalArgumentException("Package/uid mismatch: uid=" + i12 + " package=" + string);
                case 2:
                    MediaBrowserServiceCompat.this.f3804e.a(new androidx.media.b(hVar, new j(message.replyTo)));
                    return;
                case 3:
                    Bundle bundle2 = data.getBundle("data_options");
                    MediaSessionCompat.a(bundle2);
                    MediaBrowserServiceCompat.this.f3804e.a(new androidx.media.c(hVar, new j(message.replyTo), data.getString("data_media_item_id"), h0.d.a(data, "data_callback_token"), bundle2));
                    return;
                case 4:
                    MediaBrowserServiceCompat.this.f3804e.a(new androidx.media.d(hVar, new j(message.replyTo), data.getString("data_media_item_id"), h0.d.a(data, "data_callback_token")));
                    return;
                case 5:
                    String string2 = data.getString("data_media_item_id");
                    d.b bVar = (d.b) data.getParcelable("data_result_receiver");
                    j jVar2 = new j(message.replyTo);
                    hVar.getClass();
                    if (!TextUtils.isEmpty(string2) && bVar != null) {
                        MediaBrowserServiceCompat.this.f3804e.a(new androidx.media.e(hVar, jVar2, string2, bVar));
                        return;
                    }
                    return;
                case 6:
                    Bundle bundle3 = data.getBundle("data_root_hints");
                    MediaSessionCompat.a(bundle3);
                    j jVar3 = new j(message.replyTo);
                    String string3 = data.getString("data_package_name");
                    MediaBrowserServiceCompat.this.f3804e.a(new androidx.media.f(data.getInt("data_calling_uid"), data.getInt("data_calling_pid"), bundle3, hVar, jVar3, string3));
                    return;
                case 7:
                    MediaBrowserServiceCompat.this.f3804e.a(new androidx.media.g(hVar, new j(message.replyTo)));
                    return;
                case 8:
                    Bundle bundle4 = data.getBundle("data_search_extras");
                    MediaSessionCompat.a(bundle4);
                    String string4 = data.getString("data_search_query");
                    d.b bVar2 = (d.b) data.getParcelable("data_result_receiver");
                    j jVar4 = new j(message.replyTo);
                    hVar.getClass();
                    if (!TextUtils.isEmpty(string4) && bVar2 != null) {
                        MediaBrowserServiceCompat.this.f3804e.a(new androidx.media.h(hVar, jVar4, string4, bundle4, bVar2));
                        return;
                    }
                    return;
                case 9:
                    Bundle bundle5 = data.getBundle("data_custom_action_extras");
                    MediaSessionCompat.a(bundle5);
                    String string5 = data.getString("data_custom_action");
                    d.b bVar3 = (d.b) data.getParcelable("data_result_receiver");
                    j jVar5 = new j(message.replyTo);
                    hVar.getClass();
                    if (!TextUtils.isEmpty(string5) && bVar3 != null) {
                        MediaBrowserServiceCompat.this.f3804e.a(new androidx.media.i(hVar, jVar5, string5, bundle5, bVar3));
                        return;
                    }
                    return;
                default:
                    Log.w("MBServiceCompat", "Unhandled message: " + message + "\n  Service version: 2\n  Client version: " + message.arg1);
                    return;
            }
        }

        @Override // android.os.Handler
        public final boolean sendMessageAtTime(Message message, long j10) {
            Bundle data = message.getData();
            data.setClassLoader(MediaBrowserCompat.class.getClassLoader());
            data.putInt("data_calling_uid", Binder.getCallingUid());
            int callingPid = Binder.getCallingPid();
            if (callingPid > 0) {
                data.putInt("data_calling_pid", callingPid);
            } else if (!data.containsKey("data_calling_pid")) {
                data.putInt("data_calling_pid", -1);
            }
            return super.sendMessageAtTime(message, j10);
        }
    }

    static {
        Log.isLoggable("MBServiceCompat", 3);
    }

    public abstract a a();

    public abstract void b();

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.f3800a.f3816b.onBind(intent);
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        f fVar = new f(this);
        this.f3800a = fVar;
        fVar.a();
    }

    @Override // android.app.Service
    public final void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
