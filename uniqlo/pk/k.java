package pk;

import an.o1;
import android.view.View;
import com.uniqlo.ja.catalogue.view.widget.FavoriteButton;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wl.b0;
import xl.d0;
import xl.s0;
import xl.w0;
import xl.y;
import xl.y0;

/* compiled from: FavoriteSelectionViewModel.kt */
/* loaded from: classes2.dex */
public final class k extends rj.a {

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final d f27566p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final b0 f27567q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final wq.o f27568r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final wq.o f27569s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final ArrayList f27570t;

    @NotNull
    public final tr.b<o1> u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f27571v;

    /* renamed from: w, reason: collision with root package name */
    public y f27572w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final ArrayList f27573x;

    /* compiled from: FavoriteSelectionViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class a extends ms.j implements Function1<Throwable, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p f27574a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f27575b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ FavoriteButton f27576c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(p pVar, boolean z10, FavoriteButton favoriteButton) {
            super(1);
            this.f27574a = pVar;
            this.f27575b = z10;
            this.f27576c = favoriteButton;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Throwable th2) {
            Intrinsics.checkNotNullParameter(th2, "<anonymous parameter 0>");
            p pVar = this.f27574a;
            boolean z10 = pVar.f27587g;
            boolean z11 = this.f27575b;
            if (z10) {
                b bVar = pVar.f27586f;
                if (bVar != null) {
                    bVar.f27549e = z11;
                }
            } else {
                pVar.f27584d = z11;
            }
            this.f27576c.setFavorite(z11);
            return Unit.f21786a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(@NotNull d useCase, @NotNull b0 productUseCase, @NotNull wq.o observeOnScheduler, @NotNull wq.o subscribeOnScheduler) {
        super(useCase);
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        Intrinsics.checkNotNullParameter(productUseCase, "productUseCase");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        this.f27566p = useCase;
        this.f27567q = productUseCase;
        this.f27568r = observeOnScheduler;
        this.f27569s = subscribeOnScheduler;
        this.f27570t = new ArrayList();
        this.u = androidx.activity.b.l("create(...)");
        this.f27571v = androidx.activity.b.l("create(...)");
        this.f27573x = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0134 A[EDGE_INSN: B:132:0x0134->B:133:0x0134 BREAK  A[LOOP:2: B:112:0x00f6->B:134:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:134:? A[LOOP:2: B:112:0x00f6->B:134:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0149  */
    /* JADX WARN: Type inference failed for: r12v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x(@NotNull View view, @NotNull pk.a colorItem, @NotNull p sizeItem) {
        int i10;
        boolean z10;
        boolean z11;
        FavoriteButton favoriteButton;
        boolean z12;
        String str;
        y yVar;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        y0 y0Var;
        y0 y0Var2;
        String str14;
        boolean z13;
        String str15;
        String str16;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(colorItem, "colorItem");
        Intrinsics.checkNotNullParameter(sizeItem, "sizeItem");
        ArrayList arrayList = this.f27570t;
        Iterator it = arrayList.iterator();
        int i11 = 0;
        while (true) {
            i10 = -1;
            if (it.hasNext()) {
                if (Intrinsics.a(((c) it.next()).f27550a, colorItem)) {
                    break;
                } else {
                    i11++;
                }
            } else {
                i11 = -1;
                break;
            }
        }
        Integer valueOf = Integer.valueOf(i11);
        if (valueOf.intValue() >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        String str17 = null;
        if (!z10) {
            valueOf = null;
        }
        if (valueOf != null) {
            int intValue = valueOf.intValue();
            Iterator<p> it2 = ((c) arrayList.get(intValue)).f27551b.iterator();
            int i12 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if (Intrinsics.a(it2.next(), sizeItem)) {
                    i10 = i12;
                    break;
                }
                i12++;
            }
            Integer valueOf2 = Integer.valueOf(i10);
            if (valueOf2.intValue() >= 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (!z11) {
                valueOf2 = null;
            }
            if (valueOf2 != null) {
                int intValue2 = valueOf2.intValue();
                if (view instanceof FavoriteButton) {
                    favoriteButton = (FavoriteButton) view;
                } else {
                    favoriteButton = null;
                }
                if (favoriteButton == null) {
                    return;
                }
                p pVar = ((c) arrayList.get(intValue)).f27551b.get(intValue2);
                boolean z14 = pVar.f27587g;
                if (z14) {
                    b bVar = pVar.f27586f;
                    if (bVar != null) {
                        z12 = bVar.f27549e;
                    } else {
                        z12 = false;
                    }
                } else {
                    z12 = pVar.f27584d;
                }
                if (z14) {
                    b bVar2 = pVar.f27586f;
                    if (bVar2 != null) {
                        bVar2.f27549e = !z12;
                    }
                } else {
                    pVar.f27584d = !z12;
                }
                if (!z12) {
                    int i13 = FavoriteButton.H;
                    favoriteButton.i(null);
                } else {
                    favoriteButton.setFavorite(false);
                }
                a aVar = new a(pVar, z12, favoriteButton);
                y yVar2 = this.f27572w;
                if (yVar2 != null) {
                    String str18 = colorItem.f27542c;
                    String str19 = sizeItem.f27583c;
                    b bVar3 = sizeItem.f27586f;
                    if (bVar3 != null) {
                        str13 = bVar3.f27547c;
                    } else {
                        str13 = null;
                    }
                    if (str13 == null) {
                        y0Var = yVar2.c(str18, str19);
                    } else {
                        List<y0> list = yVar2.f36184m;
                        if (list != null) {
                            Iterator it3 = list.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    y0Var2 = it3.next();
                                    y0 y0Var3 = (y0) y0Var2;
                                    d0 d0Var = y0Var3.f36201b;
                                    if (d0Var != null) {
                                        str14 = d0Var.f35845b;
                                    } else {
                                        str14 = null;
                                    }
                                    if (Intrinsics.a(str14, str18)) {
                                        w0 w0Var = y0Var3.h;
                                        if (w0Var != null) {
                                            str15 = w0Var.f36161b;
                                        } else {
                                            str15 = null;
                                        }
                                        if (Intrinsics.a(str15, str19)) {
                                            s0 s0Var = y0Var3.f36208j;
                                            if (s0Var != null) {
                                                str16 = s0Var.f36072b;
                                            } else {
                                                str16 = null;
                                            }
                                            if (Intrinsics.a(str16, str13)) {
                                                z13 = true;
                                                if (!z13) {
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                    z13 = false;
                                    if (!z13) {
                                    }
                                } else {
                                    y0Var2 = 0;
                                    break;
                                }
                            }
                            y0Var = y0Var2;
                        } else {
                            y0Var = null;
                        }
                    }
                    if (y0Var != null) {
                        str = y0Var.f36202c;
                        yVar = this.f27572w;
                        if (yVar == null) {
                            str2 = yVar.f36174b;
                        } else {
                            str2 = null;
                        }
                        if (str2 == null) {
                            if (yVar != null) {
                                str3 = yVar.f36182k;
                            } else {
                                str3 = null;
                            }
                            if (str3 != null) {
                                if (yVar != null) {
                                    str4 = yVar.h;
                                } else {
                                    str4 = null;
                                }
                                if (str4 != null) {
                                    xq.a aVar2 = this.f29715i;
                                    if (z12) {
                                        b0 b0Var = this.f27567q;
                                        if (yVar != null) {
                                            str11 = yVar.f36174b;
                                        } else {
                                            str11 = null;
                                        }
                                        if (str11 == null) {
                                            str12 = "";
                                        } else {
                                            str12 = str11;
                                        }
                                        String str20 = colorItem.f27541b;
                                        String str21 = sizeItem.f27582b;
                                        b bVar4 = sizeItem.f27586f;
                                        if (bVar4 != null) {
                                            str17 = bVar4.f27546b;
                                        }
                                        or.a.a(or.c.f(b0Var.G(str12, str20, str21, str17, str), aVar, new n(this, str)), aVar2);
                                        return;
                                    }
                                    b0 b0Var2 = this.f27567q;
                                    if (yVar != null) {
                                        str5 = yVar.f36182k;
                                    } else {
                                        str5 = null;
                                    }
                                    if (str5 == null) {
                                        str6 = "";
                                    } else {
                                        str6 = str5;
                                    }
                                    if (yVar != null) {
                                        str7 = yVar.h;
                                    } else {
                                        str7 = null;
                                    }
                                    if (str7 == null) {
                                        str8 = "";
                                    } else {
                                        str8 = str7;
                                    }
                                    if (yVar != null) {
                                        str9 = yVar.f36174b;
                                    } else {
                                        str9 = null;
                                    }
                                    if (str9 == null) {
                                        str10 = "";
                                    } else {
                                        str10 = str9;
                                    }
                                    String str22 = colorItem.f27541b;
                                    String str23 = sizeItem.f27582b;
                                    b bVar5 = sizeItem.f27586f;
                                    if (bVar5 != null) {
                                        str17 = bVar5.f27546b;
                                    }
                                    or.a.a(or.c.f(b0Var2.F(str6, str8, str10, str22, str23, str17, str), aVar, new o(this, str)), aVar2);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                str = null;
                yVar = this.f27572w;
                if (yVar == null) {
                }
                if (str2 == null) {
                }
            }
        }
    }
}
