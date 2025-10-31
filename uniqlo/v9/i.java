package v9;

import i9.q1;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import v9.a;

/* compiled from: CardRegistrationFragment.kt */
/* loaded from: classes.dex */
public final class i extends ms.j implements Function1<y9.g, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f33241a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(e eVar) {
        super(1);
        this.f33241a = eVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(y9.g gVar) {
        e eVar = this.f33241a;
        d0 d0Var = eVar.f33216i0;
        if (d0Var != null) {
            q1 q1Var = eVar.f33217j0;
            if (q1Var != null) {
                int selectionStart = q1Var.F.getSelectionStart();
                String str = d0Var.f33208s.f15070b;
                if (str == null) {
                    str = "";
                }
                a.Companion.getClass();
                a a10 = a.C0477a.a(str);
                int numberLength = a10.getNumberLength();
                String formattedNumber = a10.getFormattedNumber(str);
                int length = formattedNumber.length();
                if (numberLength <= length) {
                    length = numberLength;
                }
                boolean z10 = false;
                String obj = formattedNumber.subSequence(0, length).toString();
                int length2 = str.length();
                int length3 = d0Var.f33212x.length();
                IntRange intRange = new IntRange(selectionStart, selectionStart);
                if (length2 <= selectionStart) {
                    selectionStart = obj.length();
                } else if (length3 < length2 && Intrinsics.a(kotlin.text.r.N(obj, intRange), " ")) {
                    selectionStart++;
                } else if (length3 > length2 && Intrinsics.a(kotlin.text.r.N(obj, intRange), " ")) {
                    int i10 = selectionStart - 1;
                    String obj2 = kotlin.text.r.H(str, i10, selectionStart).toString();
                    a a11 = a.C0477a.a(obj2);
                    obj = a11.getFormattedNumber(obj2);
                    selectionStart = i10;
                    a10 = a11;
                }
                d0Var.f33212x = obj;
                int length4 = obj.length();
                h1.n nVar = d0Var.f33214z;
                if (length4 >= 7) {
                    if (a10 == a.UNKNOWN) {
                        z10 = true;
                    }
                    nVar.s(z10);
                } else {
                    nVar.s(false);
                }
                d0Var.f33209t.s(Integer.valueOf(a10.getImageRes()));
                if (!Intrinsics.a(str, obj)) {
                    d0Var.F.c(new Pair<>(obj, Integer.valueOf(selectionStart)));
                }
                if (obj.length() == numberLength) {
                    d0Var.H.c(y9.g.f36739a);
                }
                d0Var.B();
                return Unit.f21786a;
            }
            Intrinsics.k("binding");
            throw null;
        }
        Intrinsics.k("viewModel");
        throw null;
    }
}
