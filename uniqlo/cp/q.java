package cp;

import ij.bi;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SubfilterChipCell.kt */
/* loaded from: classes2.dex */
public final class q extends ms.j implements Function1<wm.e, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f11235a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ bi f11236b;

    /* compiled from: SubfilterChipCell.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f11237a;

        static {
            int[] iArr = new int[wm.f.values().length];
            try {
                iArr[wm.f.GENDER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[wm.f.HEIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[wm.f.COLOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[wm.f.SIZE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f11237a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(p pVar, bi biVar) {
        super(1);
        this.f11235a = pVar;
        this.f11236b = biVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(wm.e eVar) {
        wm.e eVar2 = eVar;
        int i10 = a.f11237a[this.f11235a.f11230d.ordinal()];
        bi biVar = this.f11236b;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 == 4) {
                        Intrinsics.c(eVar2);
                        p.C(biVar, eVar2);
                    }
                } else {
                    Intrinsics.c(eVar2);
                    p.z(biVar, eVar2);
                }
            } else {
                Intrinsics.c(eVar2);
                p.B(biVar, eVar2);
            }
        } else {
            Intrinsics.c(eVar2);
            p.A(biVar, eVar2);
        }
        return Unit.f21786a;
    }
}
