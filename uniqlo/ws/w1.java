package ws;

import org.jetbrains.annotations.NotNull;

/* compiled from: JobSupport.kt */
/* loaded from: classes2.dex */
public final class w1 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final bt.y f35008a = new bt.y("COMPLETING_ALREADY");

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final bt.y f35009b = new bt.y("COMPLETING_WAITING_CHILDREN");

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public static final bt.y f35010c = new bt.y("COMPLETING_RETRY");

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public static final bt.y f35011d = new bt.y("TOO_LATE_TO_CANCEL");

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public static final bt.y f35012e = new bt.y("SEALED");

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public static final b1 f35013f = new b1(false);

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public static final b1 f35014g = new b1(true);

    public static final Object a(Object obj) {
        k1 k1Var;
        j1 j1Var;
        if (obj instanceof k1) {
            k1Var = (k1) obj;
        } else {
            k1Var = null;
        }
        if (k1Var != null && (j1Var = k1Var.f34944a) != null) {
            return j1Var;
        }
        return obj;
    }
}
