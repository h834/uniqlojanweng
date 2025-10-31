package h9;

import android.content.SharedPreferences;
import com.fastretailing.data.common.entity.SPAResponseT;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import vt.a;

/* compiled from: PaymentDataManager.kt */
/* loaded from: classes.dex */
public final class z<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f15743a;

    public z(q qVar) {
        this.f15743a = qVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        List<k9.f> list;
        List<k9.k> list2;
        List<k9.m> list3;
        k9.f fVar;
        k9.k kVar;
        k9.m mVar;
        n9.h hVar;
        List<k9.m> c10;
        T t7;
        List<k9.k> b9;
        T t10;
        List<k9.f> a10;
        T t11;
        SPAResponseT accounts = (SPAResponseT) obj;
        Intrinsics.checkNotNullParameter(accounts, "accounts");
        a.C0488a c0488a = vt.a.f33658a;
        c0488a.a("PaymentDataManager::SUCCESS::fetchPaymentAccounts", new Object[0]);
        k9.c cVar = (k9.c) accounts.getResult();
        q qVar = this.f15743a;
        s0 s0Var = qVar.f15698i;
        if (s0Var != null) {
            SharedPreferences sharedPreferences = s0Var.f15730a;
            if (sharedPreferences != null) {
                String str = "";
                String string = sharedPreferences.getString("designated_id", "");
                if (cVar != null) {
                    list = cVar.a();
                } else {
                    list = null;
                }
                if (cVar != null) {
                    list2 = cVar.b();
                } else {
                    list2 = null;
                }
                if (cVar != null) {
                    list3 = cVar.c();
                } else {
                    list3 = null;
                }
                k9.c cVar2 = new k9.c(list, list2, list3);
                c0488a.a("PaymentDataManager::default: " + string + ", list : " + cVar2, new Object[0]);
                if (cVar != null && (a10 = cVar.a()) != null) {
                    Iterator<T> it = a10.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            t11 = it.next();
                            if (Intrinsics.a(((k9.f) t11).e(), string)) {
                                break;
                            }
                        } else {
                            t11 = (T) null;
                            break;
                        }
                    }
                    fVar = t11;
                } else {
                    fVar = null;
                }
                if (cVar != null && (b9 = cVar.b()) != null) {
                    Iterator<T> it2 = b9.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            t10 = it2.next();
                            if (Intrinsics.a(((k9.k) t10).g(), string)) {
                                break;
                            }
                        } else {
                            t10 = (T) null;
                            break;
                        }
                    }
                    kVar = t10;
                } else {
                    kVar = null;
                }
                if (cVar != null && (c10 = cVar.c()) != null) {
                    Iterator<T> it3 = c10.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            t7 = it3.next();
                            if (Intrinsics.a(((k9.m) t7).a(), string)) {
                                break;
                            }
                        } else {
                            t7 = (T) null;
                            break;
                        }
                    }
                    mVar = t7;
                } else {
                    mVar = null;
                }
                if (fVar != null) {
                    String e10 = fVar.e();
                    if (e10 == null) {
                        e10 = "";
                    }
                    String d5 = fVar.d();
                    if (d5 == null) {
                        d5 = "";
                    }
                    hVar = new n9.h(e10, "UQPAY_BANK", d5);
                } else {
                    hVar = null;
                }
                if (kVar != null) {
                    String g4 = kVar.g();
                    if (g4 == null) {
                        g4 = "";
                    }
                    String e11 = kVar.e();
                    if (e11 == null) {
                        e11 = "";
                    }
                    hVar = new n9.h(g4, "UQPAY_CREDIT_CARD", e11);
                }
                if (mVar != null) {
                    String a11 = mVar.a();
                    if (a11 == null) {
                        a11 = "";
                    }
                    String b10 = mVar.b();
                    if (b10 != null) {
                        str = b10;
                    }
                    hVar = new n9.h(a11, "UQPAY_D_PAY", str);
                }
                a.C0488a c0488a2 = vt.a.f33658a;
                c0488a2.a("PaymentDataManager::defaultPayment : " + hVar, new Object[0]);
                if (hVar != null) {
                    s0 s0Var2 = qVar.f15698i;
                    if (s0Var2 != null) {
                        String json = new jh.h().j(hVar);
                        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                        Intrinsics.checkNotNullParameter(json, "json");
                        c0488a2.a(a0.a.k("putDefaultCard : ", json), new Object[0]);
                        SharedPreferences sharedPreferences2 = s0Var2.f15730a;
                        if (sharedPreferences2 != null) {
                            a0.a.r(sharedPreferences2, "default_card", json);
                        } else {
                            Intrinsics.k("sharedPreferences");
                            throw null;
                        }
                    } else {
                        Intrinsics.k("local");
                        throw null;
                    }
                } else {
                    s0 s0Var3 = qVar.f15698i;
                    if (s0Var3 != null) {
                        c0488a2.a("removeDefaultCard", new Object[0]);
                        SharedPreferences sharedPreferences3 = s0Var3.f15730a;
                        if (sharedPreferences3 != null) {
                            sharedPreferences3.edit().remove("default_card").apply();
                        } else {
                            Intrinsics.k("sharedPreferences");
                            throw null;
                        }
                    } else {
                        Intrinsics.k("local");
                        throw null;
                    }
                }
                qVar.f15704o.c(cVar2);
                return;
            }
            Intrinsics.k("sharedPreferences");
            throw null;
        }
        Intrinsics.k("local");
        throw null;
    }
}
