package zi;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.webkit.WebView;

/* compiled from: QueueITWaitingRoomView.java */
/* loaded from: classes2.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final hb.b f38472a;

    /* renamed from: b, reason: collision with root package name */
    public final androidx.datastore.preferences.protobuf.f f38473b;

    /* renamed from: c, reason: collision with root package name */
    public final s f38474c;

    /* renamed from: d, reason: collision with root package name */
    public final Context f38475d;

    /* renamed from: e, reason: collision with root package name */
    public final a f38476e = new a();

    /* renamed from: f, reason: collision with root package name */
    public final b f38477f = new b();

    /* renamed from: g, reason: collision with root package name */
    public final c f38478g = new c();
    public final d h = new d();

    /* renamed from: i, reason: collision with root package name */
    public final e f38479i = new e();

    /* renamed from: j, reason: collision with root package name */
    public final f f38480j = new f();

    /* renamed from: k, reason: collision with root package name */
    public final g f38481k = new g();

    /* compiled from: QueueITWaitingRoomView.java */
    /* loaded from: classes2.dex */
    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            String stringExtra = intent.getStringExtra("queue-it-token");
            r rVar = r.this;
            rVar.getClass();
            rVar.f38473b.B(new n2.p(stringExtra));
        }
    }

    /* compiled from: QueueITWaitingRoomView.java */
    /* loaded from: classes2.dex */
    public class b extends BroadcastReceiver {
        public b() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            r.this.f38473b.h(zi.a.SSL_ERROR, intent.getStringExtra("error-message"));
        }
    }

    /* compiled from: QueueITWaitingRoomView.java */
    /* loaded from: classes2.dex */
    public class c extends BroadcastReceiver {
        public c() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            r.this.f38473b.C(intent.getExtras().getString("url"));
        }
    }

    /* compiled from: QueueITWaitingRoomView.java */
    /* loaded from: classes2.dex */
    public class d extends BroadcastReceiver {
        public d() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            r.this.f38473b.I();
        }
    }

    /* compiled from: QueueITWaitingRoomView.java */
    /* loaded from: classes2.dex */
    public class e extends BroadcastReceiver {
        public e() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            r.this.f38473b.X();
        }
    }

    /* compiled from: QueueITWaitingRoomView.java */
    /* loaded from: classes2.dex */
    public class f extends BroadcastReceiver {
        public f() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            r.this.f38473b.H(null);
        }
    }

    /* compiled from: QueueITWaitingRoomView.java */
    /* loaded from: classes2.dex */
    public class g extends BroadcastReceiver {
        public g() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            r rVar = r.this;
            z1.a a10 = z1.a.a((Context) rVar.f38472a.f15764b);
            a10.d(rVar.f38476e);
            a10.d(rVar.f38478g);
            a10.d(rVar.f38481k);
            a10.d(rVar.h);
            a10.d(rVar.f38477f);
            a10.d(rVar.f38479i);
            a10.d(rVar.f38480j);
        }
    }

    public r(androidx.fragment.app.v vVar, k kVar, s sVar) {
        a7.g.f344b = new WebView(vVar).getSettings().getUserAgentString();
        this.f38475d = vVar;
        this.f38473b = kVar;
        this.f38472a = new hb.b(vVar, 9);
        this.f38474c = sVar;
    }
}
