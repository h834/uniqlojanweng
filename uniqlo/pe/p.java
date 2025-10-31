package pe;

import android.app.Activity;
import androidx.annotation.NonNull;
import com.google.firebase.auth.FirebaseAuth;
import java.util.concurrent.Executor;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes2.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final FirebaseAuth f27424a;

    /* renamed from: b, reason: collision with root package name */
    public final Long f27425b;

    /* renamed from: c, reason: collision with root package name */
    public final r f27426c;

    /* renamed from: d, reason: collision with root package name */
    public final Executor f27427d;

    /* renamed from: e, reason: collision with root package name */
    public final String f27428e;

    /* renamed from: f, reason: collision with root package name */
    public final Activity f27429f;

    /* renamed from: g, reason: collision with root package name */
    public final q f27430g;
    public boolean h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f27431i;

    /* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final FirebaseAuth f27432a;

        /* renamed from: b, reason: collision with root package name */
        public String f27433b;

        /* renamed from: c, reason: collision with root package name */
        public Long f27434c;

        /* renamed from: d, reason: collision with root package name */
        public r f27435d;

        /* renamed from: e, reason: collision with root package name */
        public Executor f27436e;

        /* renamed from: f, reason: collision with root package name */
        public Activity f27437f;

        /* renamed from: g, reason: collision with root package name */
        public q f27438g;

        public a(@NonNull FirebaseAuth firebaseAuth) {
            com.google.android.gms.common.internal.r.j(firebaseAuth);
            this.f27432a = firebaseAuth;
        }
    }

    public p(FirebaseAuth firebaseAuth, Long l10, r rVar, Executor executor, String str, Activity activity, q qVar) {
        this.f27424a = firebaseAuth;
        this.f27428e = str;
        this.f27425b = l10;
        this.f27426c = rVar;
        this.f27429f = activity;
        this.f27427d = executor;
        this.f27430g = qVar;
    }
}
