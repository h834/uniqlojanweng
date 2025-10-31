package a8;

import android.app.Application;
import android.content.Context;
import java.util.UUID;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ra.a;

/* compiled from: LoginHashProviderImpl.kt */
/* loaded from: classes.dex */
public final class e0 implements b0 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f396a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final q8.a f397b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final a f398c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f399d;

    public e0(@NotNull Application context, @NotNull q8.a newPreferences, @NotNull a androidIdProvider, @NotNull String brandName) {
        c0 c0Var;
        String code;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(newPreferences, "newPreferences");
        Intrinsics.checkNotNullParameter(androidIdProvider, "androidIdProvider");
        Intrinsics.checkNotNullParameter(brandName, "brand");
        this.f396a = context;
        this.f397b = newPreferences;
        this.f398c = androidIdProvider;
        c0.Companion.getClass();
        Intrinsics.checkNotNullParameter(brandName, "brandName");
        c0[] values = c0.values();
        int length = values.length;
        int i10 = 0;
        while (true) {
            if (i10 < length) {
                c0Var = values[i10];
                if (Intrinsics.a(c0Var.getBrand(), brandName)) {
                    break;
                } else {
                    i10++;
                }
            } else {
                c0Var = null;
                break;
            }
        }
        this.f399d = (c0Var == null || (code = c0Var.getCode()) == null) ? c0.OTHER.getCode() : code;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // a8.b0
    @NotNull
    public final String a() {
        Pair pair;
        String str;
        q8.a aVar = this.f397b;
        String u = aVar.u();
        try {
            a.C0408a a10 = ra.a.a(this.f396a);
            boolean z10 = a10.f29602b;
            String str2 = a10.f29601a;
            if (!z10 && !Intrinsics.a(str2, "00000000-0000-0000-0000-000000000000") && !Intrinsics.a(str2, "0000-0000")) {
                pair = new Pair(Boolean.TRUE, str2);
            } else {
                pair = new Pair(Boolean.FALSE, str2);
            }
        } catch (Exception unused) {
            pair = new Pair(Boolean.FALSE, null);
        }
        if (((Boolean) pair.f21784a).booleanValue() && (str = (String) pair.f21785b) != null) {
            return b(u, str, d0.ADVERTISING_ID.getMethod());
        }
        String a11 = this.f398c.a();
        if (a11 != null) {
            return b(u, a11, d0.ANDROID_ID.getMethod());
        }
        String d02 = aVar.d0();
        if (d02 == null) {
            d02 = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(d02, "toString(...)");
            aVar.G(d02);
        }
        StringBuilder o10 = a0.a.o(d02);
        o10.append(c(d0.UUID.getMethod(), "2"));
        return o10.toString();
    }

    public final String b(String str, String str2, String str3) {
        if (!Intrinsics.a(str, str2)) {
            StringBuilder o10 = a0.a.o(str2);
            o10.append(c(str3, "1"));
            if (!Intrinsics.a(str, o10.toString())) {
                StringBuilder o11 = a0.a.o(str2);
                o11.append(c(str3, "2"));
                return o11.toString();
            }
            return str;
        }
        return str;
    }

    public final String c(String str, String str2) {
        return a0.f.n(new Object[]{this.f399d, str, str2}, 3, "-%s-%s-%s", "format(...)");
    }
}
