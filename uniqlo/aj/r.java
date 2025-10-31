package aj;

import android.content.Context;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: IconForm.kt */
/* loaded from: classes2.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final Drawable f1101a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final s f1102b;

    /* renamed from: c, reason: collision with root package name */
    public final int f1103c;

    /* renamed from: d, reason: collision with root package name */
    public final int f1104d;

    /* renamed from: e, reason: collision with root package name */
    public final int f1105e;

    /* renamed from: f, reason: collision with root package name */
    public final int f1106f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final String f1107g;

    /* compiled from: IconForm.kt */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public Drawable f1108a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public s f1109b;

        /* renamed from: c, reason: collision with root package name */
        public int f1110c;

        /* renamed from: d, reason: collision with root package name */
        public int f1111d;

        /* renamed from: e, reason: collision with root package name */
        public int f1112e;

        /* renamed from: f, reason: collision with root package name */
        public int f1113f;

        /* renamed from: g, reason: collision with root package name */
        @NotNull
        public final String f1114g;

        public a(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.f1109b = s.START;
            float f10 = 28;
            this.f1110c = a0.a.c(1, f10);
            this.f1111d = a0.a.c(1, f10);
            this.f1112e = a0.a.c(1, 8);
            this.f1113f = -1;
            this.f1114g = "";
        }
    }

    public r(a aVar) {
        this.f1101a = aVar.f1108a;
        this.f1102b = aVar.f1109b;
        this.f1103c = aVar.f1110c;
        this.f1104d = aVar.f1111d;
        this.f1105e = aVar.f1112e;
        this.f1106f = aVar.f1113f;
        this.f1107g = aVar.f1114g;
    }
}
