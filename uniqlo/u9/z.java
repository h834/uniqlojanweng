package u9;

import jp.cafis.sppay.sdk.dto.account.CSPAccountRegisterResultDto;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BankInputFormViewModel.kt */
/* loaded from: classes.dex */
public final class z<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i0 f32467a;

    public z(i0 i0Var) {
        this.f32467a = i0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    @Override // yq.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        boolean z10;
        String accountNum;
        String str;
        boolean z11;
        String branchCode;
        a1 a1Var;
        a1 a1Var2;
        String codeBFF;
        String codeBFF2;
        boolean z12;
        boolean z13;
        boolean z14;
        CSPAccountRegisterResultDto it = (CSPAccountRegisterResultDto) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        i0 i0Var = this.f32467a;
        h9.q qVar = i0Var.f32404p;
        h1.o<String> oVar = i0Var.f32412y;
        String str2 = oVar.f15070b;
        boolean z15 = false;
        if (str2 != null) {
            if (str2.length() > 0) {
                z14 = true;
            } else {
                z14 = false;
            }
            if (z14) {
                z10 = true;
                if (!z10) {
                    accountNum = oVar.f15070b;
                } else {
                    accountNum = it.getAccountNum();
                }
                String str3 = accountNum;
                h1.o<String> oVar2 = i0Var.f32411x;
                str = oVar2.f15070b;
                if (str != null) {
                    if (str.length() > 0) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (z13) {
                        z11 = true;
                        if (z11) {
                            branchCode = oVar2.f15070b;
                        } else {
                            branchCode = it.getBranchCode();
                        }
                        String str4 = branchCode;
                        h1.o<a1> oVar3 = i0Var.f32410w;
                        a1Var = oVar3.f15070b;
                        if (a1Var != null && (codeBFF2 = a1Var.getCodeBFF()) != null) {
                            if (codeBFF2.length() <= 0) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (z12) {
                                z15 = true;
                            }
                        }
                        if (z15) {
                            a1Var2 = oVar3.f15070b;
                            if (a1Var2 == null) {
                                codeBFF = null;
                                return qVar.a(new k9.d("BANK_ACCOUNT", it.getAccountMethod(), null, new k9.z(i0Var.N, str3, i0Var.M, str4, codeBFF, i0Var.y()), null, 16), true);
                            }
                        } else {
                            a1Var2 = a1.SAVINGS;
                        }
                        codeBFF = a1Var2.getCodeBFF();
                        return qVar.a(new k9.d("BANK_ACCOUNT", it.getAccountMethod(), null, new k9.z(i0Var.N, str3, i0Var.M, str4, codeBFF, i0Var.y()), null, 16), true);
                    }
                }
                z11 = false;
                if (z11) {
                }
                String str42 = branchCode;
                h1.o<a1> oVar32 = i0Var.f32410w;
                a1Var = oVar32.f15070b;
                if (a1Var != null) {
                    if (codeBFF2.length() <= 0) {
                    }
                    if (z12) {
                    }
                }
                if (z15) {
                }
                codeBFF = a1Var2.getCodeBFF();
                return qVar.a(new k9.d("BANK_ACCOUNT", it.getAccountMethod(), null, new k9.z(i0Var.N, str3, i0Var.M, str42, codeBFF, i0Var.y()), null, 16), true);
            }
        }
        z10 = false;
        if (!z10) {
        }
        String str32 = accountNum;
        h1.o<String> oVar22 = i0Var.f32411x;
        str = oVar22.f15070b;
        if (str != null) {
        }
        z11 = false;
        if (z11) {
        }
        String str422 = branchCode;
        h1.o<a1> oVar322 = i0Var.f32410w;
        a1Var = oVar322.f15070b;
        if (a1Var != null) {
        }
        if (z15) {
        }
        codeBFF = a1Var2.getCodeBFF();
        return qVar.a(new k9.d("BANK_ACCOUNT", it.getAccountMethod(), null, new k9.z(i0Var.N, str32, i0Var.M, str422, codeBFF, i0Var.y()), null, 16), true);
    }
}
