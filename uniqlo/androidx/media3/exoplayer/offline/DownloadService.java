package androidx.media3.exoplayer.offline;

import ac.g;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import d2.k;
import d2.y;
import java.util.HashMap;

/* loaded from: classes.dex */
public abstract class DownloadService extends Service {

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap<Class<? extends DownloadService>, a> f4880c = new HashMap<>();

    /* renamed from: a, reason: collision with root package name */
    public a f4881a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f4882b;

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public DownloadService f4883a;

        public a() {
            throw null;
        }
    }

    public abstract r2.a a();

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        throw new UnsupportedOperationException();
    }

    @Override // android.app.Service
    public final void onCreate() {
        boolean z10;
        a aVar = f4880c.get(getClass());
        if (aVar != null) {
            this.f4881a = aVar;
            if (aVar.f4883a == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            g.i(z10);
            aVar.f4883a = this;
            throw null;
        }
        int i10 = y.f11361a;
        a();
        throw null;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        boolean z10;
        a aVar = this.f4881a;
        aVar.getClass();
        if (aVar.f4883a == this) {
            z10 = true;
        } else {
            z10 = false;
        }
        g.i(z10);
        aVar.f4883a = null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x008f, code lost:
    
        if (r2.equals("androidx.media3.exoplayer.downloadService.action.REMOVE_DOWNLOAD") == false) goto L54;
     */
    @Override // android.app.Service
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int onStartCommand(Intent intent, int i10, int i11) {
        String str;
        String str2;
        boolean z10;
        char c10 = 1;
        if (intent != null) {
            str = intent.getAction();
            str2 = intent.getStringExtra("content_id");
            boolean z11 = this.f4882b;
            if (!intent.getBooleanExtra("foreground", false) && !"androidx.media3.exoplayer.downloadService.action.RESTART".equals(str)) {
                z10 = false;
            } else {
                z10 = true;
            }
            this.f4882b = z11 | z10;
        } else {
            str = null;
            str2 = null;
        }
        if (str == null) {
            str = "androidx.media3.exoplayer.downloadService.action.INIT";
        }
        this.f4881a.getClass();
        switch (str.hashCode()) {
            case -2068303304:
                if (str.equals("androidx.media3.exoplayer.downloadService.action.SET_STOP_REASON")) {
                    c10 = 0;
                    break;
                }
                c10 = 65535;
                break;
            case -1192305801:
                break;
            case -659421309:
                if (str.equals("androidx.media3.exoplayer.downloadService.action.RESTART")) {
                    c10 = 2;
                    break;
                }
                c10 = 65535;
                break;
            case -238450692:
                if (str.equals("androidx.media3.exoplayer.downloadService.action.INIT")) {
                    c10 = 3;
                    break;
                }
                c10 = 65535;
                break;
            case 32678949:
                if (str.equals("androidx.media3.exoplayer.downloadService.action.RESUME_DOWNLOADS")) {
                    c10 = 4;
                    break;
                }
                c10 = 65535;
                break;
            case 464223742:
                if (str.equals("androidx.media3.exoplayer.downloadService.action.REMOVE_ALL_DOWNLOADS")) {
                    c10 = 5;
                    break;
                }
                c10 = 65535;
                break;
            case 829812082:
                if (str.equals("androidx.media3.exoplayer.downloadService.action.ADD_DOWNLOAD")) {
                    c10 = 6;
                    break;
                }
                c10 = 65535;
                break;
            case 845668953:
                if (str.equals("androidx.media3.exoplayer.downloadService.action.SET_REQUIREMENTS")) {
                    c10 = 7;
                    break;
                }
                c10 = 65535;
                break;
            case 1746253622:
                if (str.equals("androidx.media3.exoplayer.downloadService.action.PAUSE_DOWNLOADS")) {
                    c10 = '\b';
                    break;
                }
                c10 = 65535;
                break;
            default:
                c10 = 65535;
                break;
        }
        switch (c10) {
            case 0:
                intent.getClass();
                if (!intent.hasExtra("stop_reason")) {
                    k.c("DownloadService", "Ignored SET_STOP_REASON: Missing stop_reason extra");
                    break;
                } else {
                    intent.getIntExtra("stop_reason", 0);
                    throw null;
                }
            case 1:
                if (str2 == null) {
                    k.c("DownloadService", "Ignored REMOVE_DOWNLOAD: Missing content_id extra");
                    break;
                } else {
                    throw null;
                }
            case 2:
            case 3:
                break;
            case 4:
                throw null;
            case 5:
                throw null;
            case 6:
                intent.getClass();
                if (((DownloadRequest) intent.getParcelableExtra("download_request")) == null) {
                    k.c("DownloadService", "Ignored ADD_DOWNLOAD: Missing download_request extra");
                    break;
                } else {
                    intent.getIntExtra("stop_reason", 0);
                    throw null;
                }
            case 7:
                intent.getClass();
                if (((s2.a) intent.getParcelableExtra("requirements")) == null) {
                    k.c("DownloadService", "Ignored SET_REQUIREMENTS: Missing requirements extra");
                    break;
                } else {
                    throw null;
                }
            case '\b':
                throw null;
            default:
                k.c("DownloadService", "Ignored unrecognized action: ".concat(str));
                break;
        }
        int i12 = y.f11361a;
        throw null;
    }

    @Override // android.app.Service
    public final void onTaskRemoved(Intent intent) {
    }
}
