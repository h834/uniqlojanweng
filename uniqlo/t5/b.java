package t5;

import a0.f;
import g5.l;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p5.i;
import p5.j;
import p5.n;
import p5.s;
import p5.v;
import p5.x;
import zr.z;

/* compiled from: DiagnosticsWorker.kt */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final String f31534a;

    static {
        String f10 = l.f("DiagnosticsWrkr");
        Intrinsics.checkNotNullExpressionValue(f10, "tagWithPrefix(\"DiagnosticsWrkr\")");
        f31534a = f10;
    }

    public static final String a(n nVar, x xVar, j jVar, List list) {
        Integer num;
        StringBuilder sb2 = new StringBuilder("\n Id \t Class Name\t Job Id\t State\t Unique Name\t Tags\t");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            s sVar = (s) it.next();
            i h = jVar.h(v.a(sVar));
            if (h != null) {
                num = Integer.valueOf(h.f27055c);
            } else {
                num = null;
            }
            String str = sVar.f27069a;
            String z10 = z.z(nVar.b(str), ",", null, null, null, 62);
            String z11 = z.z(xVar.a(str), ",", null, null, null, 62);
            StringBuilder o10 = f.o("\n", str, "\t ");
            o10.append(sVar.f27071c);
            o10.append("\t ");
            o10.append(num);
            o10.append("\t ");
            o10.append(sVar.f27070b.name());
            o10.append("\t ");
            o10.append(z10);
            o10.append("\t ");
            o10.append(z11);
            o10.append('\t');
            sb2.append(o10.toString());
        }
        String sb3 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(sb3, "StringBuilder().apply(builderAction).toString()");
        return sb3;
    }
}
