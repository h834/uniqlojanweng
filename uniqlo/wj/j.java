package wj;

import android.net.Uri;
import java.util.List;
import jj.jq;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lj.o0;
import org.jetbrains.annotations.NotNull;

/* compiled from: BarcodeReaderViewModel.kt */
/* loaded from: classes2.dex */
public final class j implements ui.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f34332a;

    /* compiled from: BarcodeReaderViewModel.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f34333a;

        static {
            int[] iArr = new int[sh.a.values().length];
            try {
                iArr[sh.a.EAN_13.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[sh.a.QR_CODE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f34333a = iArr;
        }
    }

    /* compiled from: BarcodeReaderViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function1<Throwable, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public static final b f34334a = new b();

        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Throwable th2) {
            Throwable it = th2;
            Intrinsics.checkNotNullParameter(it, "it");
            return Unit.f21786a;
        }
    }

    /* compiled from: BarcodeReaderViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function1<Pair<? extends String, ? extends ul.c>, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ y f34335a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f34336b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(y yVar, String str) {
            super(1);
            this.f34335a = yVar;
            this.f34336b = str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends String, ? extends ul.c> pair) {
            Pair<? extends String, ? extends ul.c> it = pair;
            Intrinsics.checkNotNullParameter(it, "it");
            A a10 = it.f21784a;
            Intrinsics.checkNotNullExpressionValue(a10, "<get-first>(...)");
            String str = (String) a10;
            B b9 = it.f21785b;
            Intrinsics.checkNotNullExpressionValue(b9, "<get-second>(...)");
            ul.c cVar = (ul.c) b9;
            vt.a.f33658a.a("onSuccess " + it, new Object[0]);
            boolean z10 = cVar.f32693a;
            y yVar = this.f34335a;
            if (z10) {
                yVar.K.c(new Pair<>(this.f34336b, str));
            } else {
                yVar.L.c(new Pair<>(str, cVar.f32694b));
            }
            return Unit.f21786a;
        }
    }

    public j(y yVar) {
        this.f34332a = yVar;
    }

    @Override // ui.a
    public final void a(@NotNull List<sh.m> resultPoints) {
        Intrinsics.checkNotNullParameter(resultPoints, "resultPoints");
    }

    @Override // ui.a
    public final void b(@NotNull ui.c result) {
        int i10;
        String host;
        String str;
        int numericValue;
        Intrinsics.checkNotNullParameter(result, "result");
        sh.k kVar = result.f32599a;
        String str2 = kVar.f30819a;
        sh.a aVar = kVar.f30822d;
        if (aVar == null) {
            i10 = -1;
        } else {
            i10 = a.f34333a[aVar.ordinal()];
        }
        boolean z10 = true;
        y yVar = this.f34332a;
        if (i10 != 1) {
            int i11 = 0;
            if (i10 != 2) {
                vt.a.f33658a.g(a0.a.k("Invalid format scanned: ", str2), new Object[0]);
                return;
            }
            if (yVar.f34357x.Y()) {
                Intrinsics.c(str2);
                boolean h = o0.h(str2);
                f fVar = yVar.f34351q;
                if (h) {
                    Intrinsics.checkNotNullParameter(str2, "<this>");
                    if (str2.length() < 24) {
                        str = "";
                    } else {
                        String c10 = o0.c(str2);
                        String substring = c10.substring(14, 38);
                        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                        String valueOf = String.valueOf(Integer.parseInt(substring, 2));
                        String substring2 = c10.substring(38, 58);
                        Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
                        String n10 = a0.f.n(new Object[]{Integer.valueOf(Integer.parseInt(substring2, 2))}, 1, "%05d", "format(...)");
                        char[] charArray = (valueOf + n10).toCharArray();
                        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
                        int length = charArray.length;
                        int i12 = 0;
                        while (i11 < length) {
                            if (i11 % 2 == 0) {
                                numericValue = Character.getNumericValue(charArray[i11]);
                            } else {
                                numericValue = Character.getNumericValue(charArray[i11]) * 3;
                            }
                            i12 += numericValue;
                            i11++;
                        }
                        str = valueOf + n10 + ((10 - (i12 % 10)) % 10);
                    }
                    fVar.Q1(str);
                    y.x(yVar, str);
                    return;
                }
                Intrinsics.checkNotNullParameter(str2, "<this>");
                if (str2.length() != 6) {
                    z10 = false;
                }
                if (z10) {
                    ir.s s12 = yVar.f34352r.r4(str2);
                    ir.n s22 = yVar.f34353s.A1();
                    Intrinsics.checkNotNullParameter(s12, "s1");
                    Intrinsics.checkNotNullParameter(s22, "s2");
                    wq.p m4 = wq.p.m(s12, s22, jq.f18884b);
                    Intrinsics.checkNotNullExpressionValue(m4, "Single.zip(s1, s2, BiFun…n { t, u -> Pair(t, u) })");
                    or.a.a(or.c.d(m4, b.f34334a, new c(yVar, str2)), yVar.f29715i);
                    return;
                }
                Intrinsics.checkNotNullParameter(str2, "<this>");
                if (!kotlin.text.r.q(str2, "cart?", false) && (host = Uri.parse(str2).getHost()) != null) {
                    i11 = (kotlin.text.r.q(host, "uniqlo.com", false) ? 1 : 0) | (kotlin.text.r.q(str2, "plst.com", false) ? 1 : 0);
                }
                if (i11 != 0) {
                    yVar.N.c(str2);
                    return;
                } else {
                    fVar.M3(str2);
                    y.x(yVar, str2);
                    return;
                }
            }
            vt.a.f33658a.g(a0.a.k("Invalid format scanned: ", str2), new Object[0]);
            return;
        }
        f fVar2 = yVar.f34351q;
        Intrinsics.c(str2);
        fVar2.Q1(str2);
        y.x(yVar, str2);
    }
}
