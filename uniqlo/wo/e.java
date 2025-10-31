package wo;

import androidx.activity.n;
import ij.lf;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ms.j;
import pm.l;
import xl.d0;
import xl.s0;
import xl.w0;
import zr.q;

/* compiled from: ChangeSkuBottomSheetDialog.kt */
/* loaded from: classes2.dex */
public final class e extends j implements Function1<pm.a, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f34853a;

    /* compiled from: ChangeSkuBottomSheetDialog.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f34854a;

        static {
            int[] iArr = new int[pm.a.values().length];
            try {
                iArr[pm.a.COLOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[pm.a.SIZE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[pm.a.LENGTH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f34854a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(i iVar) {
        super(1);
        this.f34853a = iVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(pm.a aVar) {
        int i10;
        ArrayList items;
        Integer num;
        int i11;
        boolean z10;
        boolean z11;
        int i12;
        boolean z12;
        boolean z13;
        pm.a aVar2 = aVar;
        if (aVar2 == null) {
            i10 = -1;
        } else {
            i10 = a.f34854a[aVar2.ordinal()];
        }
        int i13 = 0;
        i iVar = this.f34853a;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    l lVar = iVar.f34863z0;
                    if (lVar != null) {
                        List<s0> list = lVar.f27643f;
                        if (list != null) {
                            List<s0> list2 = list;
                            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                Iterator<T> it = list2.iterator();
                                while (it.hasNext()) {
                                    String str = ((s0) it.next()).f36073c;
                                    if (str != null) {
                                        i12 = str.length();
                                    } else {
                                        i12 = 0;
                                    }
                                    if (i12 > 3) {
                                        z12 = true;
                                    } else {
                                        z12 = false;
                                    }
                                    if (z12) {
                                        z13 = true;
                                        break;
                                    }
                                }
                            }
                            z13 = false;
                            if (z13) {
                                num = 3;
                            } else {
                                num = null;
                            }
                            l lVar2 = iVar.f34863z0;
                            if (lVar2 != null) {
                                List<s0> list3 = lVar2.f27643f;
                                if (list3 != null) {
                                    List<s0> list4 = list3;
                                    items = new ArrayList(q.i(list4));
                                    for (s0 s0Var : list4) {
                                        l lVar3 = iVar.f34863z0;
                                        if (lVar3 != null) {
                                            items.add(new c(s0Var, lVar3));
                                        } else {
                                            Intrinsics.k("viewModel");
                                            throw null;
                                        }
                                    }
                                } else {
                                    Intrinsics.k("lengths");
                                    throw null;
                                }
                            } else {
                                Intrinsics.k("viewModel");
                                throw null;
                            }
                        } else {
                            Intrinsics.k("lengths");
                            throw null;
                        }
                    } else {
                        Intrinsics.k("viewModel");
                        throw null;
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                l lVar4 = iVar.f34863z0;
                if (lVar4 != null) {
                    List<w0> list5 = lVar4.f27642e;
                    if (list5 != null) {
                        List<w0> list6 = list5;
                        if (!(list6 instanceof Collection) || !list6.isEmpty()) {
                            Iterator<T> it2 = list6.iterator();
                            while (it2.hasNext()) {
                                String str2 = ((w0) it2.next()).f36162c;
                                if (str2 != null) {
                                    i11 = str2.length();
                                } else {
                                    i11 = 0;
                                }
                                if (i11 > 3) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (z10) {
                                    z11 = true;
                                    break;
                                }
                            }
                        }
                        z11 = false;
                        if (z11) {
                            num = 3;
                        } else {
                            num = null;
                        }
                        l lVar5 = iVar.f34863z0;
                        if (lVar5 != null) {
                            List<w0> list7 = lVar5.f27642e;
                            if (list7 != null) {
                                List<w0> list8 = list7;
                                items = new ArrayList(q.i(list8));
                                for (w0 w0Var : list8) {
                                    l lVar6 = iVar.f34863z0;
                                    if (lVar6 != null) {
                                        items.add(new d(w0Var, lVar6));
                                    } else {
                                        Intrinsics.k("viewModel");
                                        throw null;
                                    }
                                }
                            } else {
                                Intrinsics.k("sizes");
                                throw null;
                            }
                        } else {
                            Intrinsics.k("viewModel");
                            throw null;
                        }
                    } else {
                        Intrinsics.k("sizes");
                        throw null;
                    }
                } else {
                    Intrinsics.k("viewModel");
                    throw null;
                }
            }
        } else {
            l lVar7 = iVar.f34863z0;
            if (lVar7 != null) {
                Map<String, d0> map = lVar7.f27641d;
                if (map != null) {
                    items = new ArrayList(map.size());
                    for (Map.Entry<String, d0> entry : map.entrySet()) {
                        String key = entry.getKey();
                        d0 value = entry.getValue();
                        l lVar8 = iVar.f34863z0;
                        if (lVar8 != null) {
                            items.add(new wo.a(key, value, lVar8));
                        } else {
                            Intrinsics.k("viewModel");
                            throw null;
                        }
                    }
                    num = null;
                } else {
                    Intrinsics.k("colors");
                    throw null;
                }
            } else {
                Intrinsics.k("viewModel");
                throw null;
            }
        }
        Intrinsics.c(aVar2);
        gp.e<gp.h> eVar = iVar.C0;
        int m4 = eVar.m();
        if (m4 >= 0) {
            while (true) {
                gp.i I = eVar.I(i13);
                Intrinsics.checkNotNullExpressionValue(I, "getItem(...)");
                if (I instanceof b) {
                    b bVar = (b) I;
                    if (bVar.f34844e == aVar2) {
                        Intrinsics.checkNotNullParameter(items, "items");
                        lf lfVar = bVar.f34846g;
                        if (lfVar != null) {
                            lfVar.E.setFixedColumnNumber(num);
                            lf lfVar2 = bVar.f34846g;
                            if (lfVar2 != null) {
                                lfVar2.E.setSkuChangeSheet(true);
                                bVar.f34845f.D(items, true);
                                lf lfVar3 = bVar.f34846g;
                                if (lfVar3 != null) {
                                    lfVar3.f15082e.post(new n(bVar, 18));
                                    return Unit.f21786a;
                                }
                                Intrinsics.k("binding");
                                throw null;
                            }
                            Intrinsics.k("binding");
                            throw null;
                        }
                        Intrinsics.k("binding");
                        throw null;
                    }
                }
                if (i13 == m4) {
                    break;
                }
                i13++;
            }
        }
        throw new IllegalArgumentException("Not found " + aVar2);
    }
}
