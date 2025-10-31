package aj;

import android.content.Context;
import android.graphics.Typeface;
import kotlin.jvm.internal.Intrinsics;
import ms.b0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TextForm.kt */
/* loaded from: classes2.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final CharSequence f1132a;

    /* renamed from: b, reason: collision with root package name */
    public final float f1133b;

    /* renamed from: c, reason: collision with root package name */
    public final int f1134c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f1135d;

    /* renamed from: e, reason: collision with root package name */
    public final int f1136e;

    /* renamed from: f, reason: collision with root package name */
    public final Typeface f1137f;

    /* renamed from: g, reason: collision with root package name */
    public final Float f1138g;
    public final int h;

    /* compiled from: TextForm.kt */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public CharSequence f1139a;

        /* renamed from: b, reason: collision with root package name */
        public float f1140b;

        /* renamed from: c, reason: collision with root package name */
        public int f1141c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f1142d;

        /* renamed from: e, reason: collision with root package name */
        public int f1143e;

        /* renamed from: f, reason: collision with root package name */
        public Typeface f1144f;

        /* renamed from: g, reason: collision with root package name */
        public Float f1145g;
        public int h;

        public a(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            b0 b0Var = b0.f23703a;
            this.f1139a = "";
            this.f1140b = 12.0f;
            this.f1141c = -1;
            this.h = 17;
        }
    }

    public u(a aVar) {
        this.f1132a = aVar.f1139a;
        this.f1133b = aVar.f1140b;
        this.f1134c = aVar.f1141c;
        this.f1135d = aVar.f1142d;
        this.f1136e = aVar.f1143e;
        this.f1137f = aVar.f1144f;
        this.f1138g = aVar.f1145g;
        this.h = aVar.h;
    }
}
