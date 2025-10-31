package com.google.firebase.ktx;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import re.a;
import re.k;
import re.q;
import re.r;
import ws.d0;
import ws.n;
import zr.p;

/* compiled from: Firebase.kt */
@Keep
@Metadata
/* loaded from: classes2.dex */
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {

    /* compiled from: Firebase.kt */
    /* loaded from: classes2.dex */
    public static final class a<T> implements re.d {

        /* renamed from: a, reason: collision with root package name */
        public static final a<T> f9922a = new a<>();

        @Override // re.d
        public final Object g(r rVar) {
            Object c10 = rVar.c(new q<>(me.a.class, Executor.class));
            Intrinsics.checkNotNullExpressionValue(c10, "c.get(Qualified.qualifie…a, Executor::class.java))");
            return n.a((Executor) c10);
        }
    }

    /* compiled from: Firebase.kt */
    /* loaded from: classes2.dex */
    public static final class b<T> implements re.d {

        /* renamed from: a, reason: collision with root package name */
        public static final b<T> f9923a = new b<>();

        @Override // re.d
        public final Object g(r rVar) {
            Object c10 = rVar.c(new q<>(me.c.class, Executor.class));
            Intrinsics.checkNotNullExpressionValue(c10, "c.get(Qualified.qualifie…a, Executor::class.java))");
            return n.a((Executor) c10);
        }
    }

    /* compiled from: Firebase.kt */
    /* loaded from: classes2.dex */
    public static final class c<T> implements re.d {

        /* renamed from: a, reason: collision with root package name */
        public static final c<T> f9924a = new c<>();

        @Override // re.d
        public final Object g(r rVar) {
            Object c10 = rVar.c(new q<>(me.b.class, Executor.class));
            Intrinsics.checkNotNullExpressionValue(c10, "c.get(Qualified.qualifie…a, Executor::class.java))");
            return n.a((Executor) c10);
        }
    }

    /* compiled from: Firebase.kt */
    /* loaded from: classes2.dex */
    public static final class d<T> implements re.d {

        /* renamed from: a, reason: collision with root package name */
        public static final d<T> f9925a = new d<>();

        @Override // re.d
        public final Object g(r rVar) {
            Object c10 = rVar.c(new q<>(me.d.class, Executor.class));
            Intrinsics.checkNotNullExpressionValue(c10, "c.get(Qualified.qualifie…a, Executor::class.java))");
            return n.a((Executor) c10);
        }
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @NotNull
    public List<re.a<?>> getComponents() {
        a.C0409a b9 = re.a.b(new q(me.a.class, d0.class));
        b9.a(new k((q<?>) new q(me.a.class, Executor.class), 1, 0));
        b9.f29625f = a.f9922a;
        re.a b10 = b9.b();
        Intrinsics.checkNotNullExpressionValue(b10, "builder(Qualified.qualif…cher()\n    }\n    .build()");
        a.C0409a b11 = re.a.b(new q(me.c.class, d0.class));
        b11.a(new k((q<?>) new q(me.c.class, Executor.class), 1, 0));
        b11.f29625f = b.f9923a;
        re.a b12 = b11.b();
        Intrinsics.checkNotNullExpressionValue(b12, "builder(Qualified.qualif…cher()\n    }\n    .build()");
        a.C0409a b13 = re.a.b(new q(me.b.class, d0.class));
        b13.a(new k((q<?>) new q(me.b.class, Executor.class), 1, 0));
        b13.f29625f = c.f9924a;
        re.a b14 = b13.b();
        Intrinsics.checkNotNullExpressionValue(b14, "builder(Qualified.qualif…cher()\n    }\n    .build()");
        a.C0409a b15 = re.a.b(new q(me.d.class, d0.class));
        b15.a(new k((q<?>) new q(me.d.class, Executor.class), 1, 0));
        b15.f29625f = d.f9925a;
        re.a b16 = b15.b();
        Intrinsics.checkNotNullExpressionValue(b16, "builder(Qualified.qualif…cher()\n    }\n    .build()");
        return p.e(b10, b12, b14, b16);
    }
}
