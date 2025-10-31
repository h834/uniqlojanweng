package sm;

import a0.f;
import h1.k;
import h1.o;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import lj.o0;
import org.jetbrains.annotations.NotNull;
import xl.d0;
import xl.s0;
import xl.w0;

/* compiled from: BindingExt.kt */
/* loaded from: classes2.dex */
public final class e extends k.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f31171a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f31172b;

    public e(o oVar, d dVar) {
        this.f31171a = oVar;
        this.f31172b = dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // h1.k.a
    public final void e(int i10, @NotNull k sender) {
        boolean z10;
        s0 s0Var;
        w0 w0Var;
        d0 d0Var;
        String str;
        Intrinsics.checkNotNullParameter(sender, "sender");
        if (sender instanceof o) {
            o oVar = (o) sender;
            tm.b bVar = (tm.b) oVar.f15070b;
            String str2 = null;
            boolean z11 = false;
            d dVar = this.f31172b;
            if (bVar != null && (d0Var = bVar.f31780b) != null) {
                o<String> oVar2 = dVar.u;
                tm.a aVar = dVar.B;
                if (aVar != null) {
                    Map<String, String> map = aVar.f31772b;
                    String str3 = d0Var.f35845b;
                    oVar2.s(map.get(str3));
                    if (str3 != null) {
                        str = o0.b(str3, d0Var.f35847d);
                    } else {
                        str = null;
                    }
                    dVar.f31163v.s(str);
                } else {
                    Intrinsics.k("storeProduct");
                    throw null;
                }
            }
            tm.b bVar2 = (tm.b) oVar.f15070b;
            if (bVar2 != null && (w0Var = bVar2.f31785g) != null) {
                if (Intrinsics.a(w0Var.f36163d, Boolean.FALSE)) {
                    o<String> oVar3 = dVar.f31164w;
                    tm.a aVar2 = dVar.B;
                    if (aVar2 != null) {
                        String str4 = aVar2.f31774d;
                        if (str4 != null) {
                            str2 = o0.b(str4, w0Var.f36162c);
                        }
                        oVar3.s(str2);
                    } else {
                        Intrinsics.k("storeProduct");
                        throw null;
                    }
                } else {
                    dVar.f31164w.s("");
                }
            }
            tm.b bVar3 = (tm.b) oVar.f15070b;
            if (bVar3 != null && (s0Var = bVar3.f31788k) != null) {
                if (Intrinsics.a(s0Var.f36074d, Boolean.FALSE)) {
                    dVar.f31165x.s(s0Var.f36073c);
                } else {
                    dVar.f31165x.s("");
                }
            }
            o<Boolean> oVar4 = dVar.f31167z;
            String str5 = dVar.f31164w.f15070b;
            if (str5 != null && str5.length() != 0) {
                z10 = false;
            } else {
                z10 = true;
            }
            oVar4.s(Boolean.valueOf(z10));
            String str6 = dVar.f31165x.f15070b;
            if (str6 == null || str6.length() == 0) {
                z11 = true;
            }
            dVar.A.s(Boolean.valueOf(z11));
            return;
        }
        StringBuilder o10 = f.o("onPropertyChanged called with sender: ", sender.getClass().getSimpleName(), " which is not holder of listener: ");
        o10.append(this.f31171a);
        throw new IllegalStateException(o10.toString());
    }
}
