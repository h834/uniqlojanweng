package u9;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import vt.a;

/* compiled from: BankSelectionViewModel.kt */
/* loaded from: classes.dex */
public final class w0<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x0 f32455a;

    public w0(x0 x0Var) {
        this.f32455a = x0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v6, types: [zr.b0] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.util.ArrayList] */
    @Override // yq.j
    public final Object apply(Object obj) {
        Integer num;
        ?? r22;
        k9.g bankResult = (k9.g) obj;
        Intrinsics.checkNotNullParameter(bankResult, "bankResult");
        a.C0488a c0488a = vt.a.f33658a;
        StringBuilder sb2 = new StringBuilder("bankSelection getBankStream size = ");
        List<k9.e> a10 = bankResult.a();
        if (a10 != null) {
            num = Integer.valueOf(a10.size());
        } else {
            num = null;
        }
        sb2.append(num);
        c0488a.a(sb2.toString(), new Object[0]);
        c0488a.a("bankSelection getBankStream = " + bankResult.a(), new Object[0]);
        x0 x0Var = this.f32455a;
        x0Var.f32463w.clear();
        ArrayList arrayList = x0Var.f32463w;
        List<k9.e> a11 = bankResult.a();
        if (a11 != null) {
            List<k9.e> list = a11;
            r22 = new ArrayList(zr.q.i(list));
            for (k9.e bank : list) {
                Intrinsics.checkNotNullParameter(bank, "bank");
                k9.s c10 = bank.c();
                if (c10 == null) {
                    c10 = k9.s.LOCALBANK;
                }
                r22.add(new n9.d(c10, bank.a(), bank.b(), bank.e(), bank.d()));
            }
        } else {
            r22 = zr.b0.f39229a;
        }
        arrayList.addAll((Collection) r22);
        x0.x(x0Var);
        return Unit.f21786a;
    }
}
