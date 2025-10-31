package vm;

import com.uniqlo.sg.catalogue.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.b0;
import zr.z;

/* compiled from: FilterOptionFactory.kt */
/* loaded from: classes2.dex */
public final class a {
    @NotNull
    public static wm.e a(@NotNull gk.m unit, wm.e eVar) {
        List list;
        List list2;
        wm.a aVar;
        List<wm.b> list3;
        wm.a aVar2;
        List<wm.d> list4;
        Intrinsics.checkNotNullParameter(unit, "unit");
        wm.g gVar = wm.g.ALL;
        List e10 = zr.p.e(gVar, wm.g.WOMEN, wm.g.MEN, wm.g.KIDS_BABY);
        ArrayList b9 = b(gVar, unit);
        if (eVar == null || (aVar2 = eVar.f34813a) == null || (list4 = aVar2.f34806c) == null || (list = z.M(list4)) == null) {
            list = b0.f39229a;
        }
        if (eVar == null || (aVar = eVar.f34813a) == null || (list3 = aVar.f34807d) == null || (list2 = z.M(list3)) == null) {
            list2 = b0.f39229a;
        }
        wm.a aVar3 = new wm.a(e10, b9, list, list2);
        wm.h c10 = c(gVar, unit);
        b0 b0Var = b0.f39229a;
        return new wm.e(aVar3, new wm.i(gVar, c10, b0Var, b0Var));
    }

    @NotNull
    public static ArrayList b(@NotNull wm.g gender, @NotNull gk.m unit) {
        boolean z10;
        Intrinsics.checkNotNullParameter(gender, "gender");
        Intrinsics.checkNotNullParameter(unit, "unit");
        wm.g gVar = wm.g.WOMEN;
        gk.m mVar = gk.m.CM;
        wm.g gVar2 = wm.g.MEN;
        wm.g gVar3 = wm.g.KIDS_BABY;
        wm.g gVar4 = wm.g.ALL;
        gk.m mVar2 = gk.m.INCH;
        List e10 = zr.p.e(new wm.h(null, null, R.string.text_all, gVar, mVar), new wm.h(null, 150, R.string.text_stylehint_product_details_filter_height_035, gVar, mVar), new wm.h(150, 155, R.string.text_stylehint_product_details_filter_height_020, gVar, mVar), new wm.h(155, 160, R.string.text_stylehint_product_details_filter_height_021, gVar, mVar), new wm.h(160, 165, R.string.text_stylehint_product_details_filter_height_022, gVar, mVar), new wm.h(165, 170, R.string.text_stylehint_product_details_filter_height_023, gVar, mVar), new wm.h(170, 175, R.string.text_stylehint_product_details_filter_height_024, gVar, mVar), new wm.h(175, null, R.string.text_stylehint_product_details_filter_height_034, gVar, mVar), new wm.h(null, null, R.string.text_all, gVar2, mVar), new wm.h(null, 160, R.string.text_stylehint_product_details_filter_height_036, gVar2, mVar), new wm.h(160, 165, R.string.text_stylehint_product_details_filter_height_022, gVar2, mVar), new wm.h(165, 170, R.string.text_stylehint_product_details_filter_height_023, gVar2, mVar), new wm.h(170, 175, R.string.text_stylehint_product_details_filter_height_024, gVar2, mVar), new wm.h(175, 180, R.string.text_stylehint_product_details_filter_height_025, gVar2, mVar), new wm.h(180, 185, R.string.text_stylehint_product_details_filter_height_026, gVar2, mVar), new wm.h(185, null, R.string.text_stylehint_product_details_filter_height_031, gVar2, mVar), new wm.h(null, null, R.string.text_all, gVar3, mVar), new wm.h(null, 60, R.string.text_stylehint_product_details_filter_height_001, gVar3, mVar), new wm.h(60, 65, R.string.text_stylehint_product_details_filter_height_002, gVar3, mVar), new wm.h(65, 70, R.string.text_stylehint_product_details_filter_height_003, gVar3, mVar), new wm.h(70, 75, R.string.text_stylehint_product_details_filter_height_004, gVar3, mVar), new wm.h(75, 80, R.string.text_stylehint_product_details_filter_height_005, gVar3, mVar), new wm.h(80, 85, R.string.text_stylehint_product_details_filter_height_006, gVar3, mVar), new wm.h(85, 90, R.string.text_stylehint_product_details_filter_height_007, gVar3, mVar), new wm.h(90, 95, R.string.text_stylehint_product_details_filter_height_008, gVar3, mVar), new wm.h(95, 100, R.string.text_stylehint_product_details_filter_height_009, gVar3, mVar), new wm.h(100, 105, R.string.text_stylehint_product_details_filter_height_010, gVar3, mVar), new wm.h(105, 110, R.string.text_stylehint_product_details_filter_height_011, gVar3, mVar), new wm.h(110, 115, R.string.text_stylehint_product_details_filter_height_012, gVar3, mVar), new wm.h(115, 120, R.string.text_stylehint_product_details_filter_height_013, gVar3, mVar), new wm.h(120, 125, R.string.text_stylehint_product_details_filter_height_014, gVar3, mVar), new wm.h(125, 130, R.string.text_stylehint_product_details_filter_height_015, gVar3, mVar), new wm.h(130, 135, R.string.text_stylehint_product_details_filter_height_016, gVar3, mVar), new wm.h(135, 140, R.string.text_stylehint_product_details_filter_height_017, gVar3, mVar), new wm.h(140, 145, R.string.text_stylehint_product_details_filter_height_018, gVar3, mVar), new wm.h(145, 150, R.string.text_stylehint_product_details_filter_height_019, gVar3, mVar), new wm.h(150, 155, R.string.text_stylehint_product_details_filter_height_020, gVar3, mVar), new wm.h(155, 160, R.string.text_stylehint_product_details_filter_height_021, gVar3, mVar), new wm.h(160, null, R.string.text_stylehint_product_details_filter_height_037, gVar3, mVar), new wm.h(null, null, R.string.text_all, gVar4, mVar), new wm.h(null, 60, R.string.text_stylehint_product_details_filter_height_001, gVar4, mVar), new wm.h(60, 65, R.string.text_stylehint_product_details_filter_height_002, gVar4, mVar), new wm.h(65, 70, R.string.text_stylehint_product_details_filter_height_003, gVar4, mVar), new wm.h(70, 75, R.string.text_stylehint_product_details_filter_height_004, gVar4, mVar), new wm.h(75, 80, R.string.text_stylehint_product_details_filter_height_005, gVar4, mVar), new wm.h(80, 85, R.string.text_stylehint_product_details_filter_height_006, gVar4, mVar), new wm.h(85, 90, R.string.text_stylehint_product_details_filter_height_007, gVar4, mVar), new wm.h(90, 95, R.string.text_stylehint_product_details_filter_height_008, gVar4, mVar), new wm.h(95, 100, R.string.text_stylehint_product_details_filter_height_009, gVar4, mVar), new wm.h(100, 105, R.string.text_stylehint_product_details_filter_height_010, gVar4, mVar), new wm.h(105, 110, R.string.text_stylehint_product_details_filter_height_011, gVar4, mVar), new wm.h(110, 115, R.string.text_stylehint_product_details_filter_height_012, gVar4, mVar), new wm.h(115, 120, R.string.text_stylehint_product_details_filter_height_013, gVar4, mVar), new wm.h(120, 125, R.string.text_stylehint_product_details_filter_height_014, gVar4, mVar), new wm.h(125, 130, R.string.text_stylehint_product_details_filter_height_015, gVar4, mVar), new wm.h(130, 135, R.string.text_stylehint_product_details_filter_height_016, gVar4, mVar), new wm.h(135, 140, R.string.text_stylehint_product_details_filter_height_017, gVar4, mVar), new wm.h(140, 145, R.string.text_stylehint_product_details_filter_height_018, gVar4, mVar), new wm.h(145, 150, R.string.text_stylehint_product_details_filter_height_019, gVar4, mVar), new wm.h(150, 155, R.string.text_stylehint_product_details_filter_height_020, gVar4, mVar), new wm.h(155, 160, R.string.text_stylehint_product_details_filter_height_021, gVar4, mVar), new wm.h(160, 165, R.string.text_stylehint_product_details_filter_height_022, gVar4, mVar), new wm.h(165, 170, R.string.text_stylehint_product_details_filter_height_023, gVar4, mVar), new wm.h(170, 175, R.string.text_stylehint_product_details_filter_height_024, gVar4, mVar), new wm.h(175, 180, R.string.text_stylehint_product_details_filter_height_025, gVar4, mVar), new wm.h(180, 185, R.string.text_stylehint_product_details_filter_height_026, gVar4, mVar), new wm.h(185, null, R.string.text_stylehint_product_details_filter_height_031, gVar4, mVar), new wm.h(null, null, R.string.text_all, gVar, mVar2), new wm.h(null, 60, R.string.text_stylehint_product_details_filter_height_032, gVar, mVar2), new wm.h(60, 62, R.string.text_stylehint_product_details_filter_height_021, gVar, mVar2), new wm.h(62, 64, R.string.text_stylehint_product_details_filter_height_022, gVar, mVar2), new wm.h(64, 66, R.string.text_stylehint_product_details_filter_height_023, gVar, mVar2), new wm.h(66, 68, R.string.text_stylehint_product_details_filter_height_024, gVar, mVar2), new wm.h(68, 70, R.string.text_stylehint_product_details_filter_height_025, gVar, mVar2), new wm.h(72, 74, R.string.text_stylehint_product_details_filter_height_026, gVar, mVar2), new wm.h(74, 76, R.string.text_stylehint_product_details_filter_height_027, gVar, mVar2), new wm.h(76, 78, R.string.text_stylehint_product_details_filter_height_028, gVar, mVar2), new wm.h(78, 80, R.string.text_stylehint_product_details_filter_height_029, gVar, mVar2), new wm.h(80, 82, R.string.text_stylehint_product_details_filter_height_030, gVar, mVar2), new wm.h(82, null, R.string.text_stylehint_product_details_filter_height_031, gVar, mVar2), new wm.h(null, null, R.string.text_all, gVar2, mVar2), new wm.h(null, 60, R.string.text_stylehint_product_details_filter_height_032, gVar2, mVar2), new wm.h(60, 62, R.string.text_stylehint_product_details_filter_height_021, gVar2, mVar2), new wm.h(62, 64, R.string.text_stylehint_product_details_filter_height_022, gVar2, mVar2), new wm.h(64, 66, R.string.text_stylehint_product_details_filter_height_023, gVar2, mVar2), new wm.h(66, 68, R.string.text_stylehint_product_details_filter_height_024, gVar2, mVar2), new wm.h(68, 70, R.string.text_stylehint_product_details_filter_height_025, gVar2, mVar2), new wm.h(72, 74, R.string.text_stylehint_product_details_filter_height_026, gVar2, mVar2), new wm.h(74, 76, R.string.text_stylehint_product_details_filter_height_027, gVar2, mVar2), new wm.h(76, 78, R.string.text_stylehint_product_details_filter_height_028, gVar2, mVar2), new wm.h(78, 80, R.string.text_stylehint_product_details_filter_height_029, gVar2, mVar2), new wm.h(80, 82, R.string.text_stylehint_product_details_filter_height_030, gVar2, mVar2), new wm.h(82, null, R.string.text_stylehint_product_details_filter_height_031, gVar2, mVar2), new wm.h(null, null, R.string.text_all, gVar3, mVar2), new wm.h(null, 22, R.string.text_stylehint_product_details_filter_height_001, gVar3, mVar2), new wm.h(22, 24, R.string.text_stylehint_product_details_filter_height_002, gVar3, mVar2), new wm.h(24, 26, R.string.text_stylehint_product_details_filter_height_003, gVar3, mVar2), new wm.h(26, 28, R.string.text_stylehint_product_details_filter_height_004, gVar3, mVar2), new wm.h(28, 30, R.string.text_stylehint_product_details_filter_height_005, gVar3, mVar2), new wm.h(30, 32, R.string.text_stylehint_product_details_filter_height_006, gVar3, mVar2), new wm.h(32, 34, R.string.text_stylehint_product_details_filter_height_007, gVar3, mVar2), new wm.h(34, 36, R.string.text_stylehint_product_details_filter_height_008, gVar3, mVar2), new wm.h(36, 38, R.string.text_stylehint_product_details_filter_height_009, gVar3, mVar2), new wm.h(38, 40, R.string.text_stylehint_product_details_filter_height_010, gVar3, mVar2), new wm.h(40, 42, R.string.text_stylehint_product_details_filter_height_011, gVar3, mVar2), new wm.h(42, 44, R.string.text_stylehint_product_details_filter_height_012, gVar3, mVar2), new wm.h(44, 46, R.string.text_stylehint_product_details_filter_height_013, gVar3, mVar2), new wm.h(46, 48, R.string.text_stylehint_product_details_filter_height_014, gVar3, mVar2), new wm.h(48, 50, R.string.text_stylehint_product_details_filter_height_015, gVar3, mVar2), new wm.h(50, 52, R.string.text_stylehint_product_details_filter_height_016, gVar3, mVar2), new wm.h(52, 54, R.string.text_stylehint_product_details_filter_height_017, gVar3, mVar2), new wm.h(54, 56, R.string.text_stylehint_product_details_filter_height_018, gVar3, mVar2), new wm.h(56, 58, R.string.text_stylehint_product_details_filter_height_019, gVar3, mVar2), new wm.h(58, 60, R.string.text_stylehint_product_details_filter_height_020, gVar3, mVar2), new wm.h(60, 62, R.string.text_stylehint_product_details_filter_height_021, gVar3, mVar2), new wm.h(62, 64, R.string.text_stylehint_product_details_filter_height_022, gVar3, mVar2), new wm.h(64, null, R.string.text_stylehint_product_details_filter_height_033, gVar3, mVar2), new wm.h(null, null, R.string.text_all, gVar4, mVar2), new wm.h(null, 22, R.string.text_stylehint_product_details_filter_height_001, gVar4, mVar2), new wm.h(22, 24, R.string.text_stylehint_product_details_filter_height_002, gVar4, mVar2), new wm.h(24, 26, R.string.text_stylehint_product_details_filter_height_003, gVar4, mVar2), new wm.h(26, 28, R.string.text_stylehint_product_details_filter_height_004, gVar4, mVar2), new wm.h(28, 30, R.string.text_stylehint_product_details_filter_height_005, gVar4, mVar2), new wm.h(30, 32, R.string.text_stylehint_product_details_filter_height_006, gVar4, mVar2), new wm.h(32, 34, R.string.text_stylehint_product_details_filter_height_007, gVar4, mVar2), new wm.h(34, 36, R.string.text_stylehint_product_details_filter_height_008, gVar4, mVar2), new wm.h(36, 38, R.string.text_stylehint_product_details_filter_height_009, gVar4, mVar2), new wm.h(38, 40, R.string.text_stylehint_product_details_filter_height_010, gVar4, mVar2), new wm.h(40, 42, R.string.text_stylehint_product_details_filter_height_011, gVar4, mVar2), new wm.h(42, 44, R.string.text_stylehint_product_details_filter_height_012, gVar4, mVar2), new wm.h(44, 46, R.string.text_stylehint_product_details_filter_height_013, gVar4, mVar2), new wm.h(46, 48, R.string.text_stylehint_product_details_filter_height_014, gVar4, mVar2), new wm.h(48, 50, R.string.text_stylehint_product_details_filter_height_015, gVar4, mVar2), new wm.h(50, 52, R.string.text_stylehint_product_details_filter_height_016, gVar4, mVar2), new wm.h(52, 54, R.string.text_stylehint_product_details_filter_height_017, gVar4, mVar2), new wm.h(54, 56, R.string.text_stylehint_product_details_filter_height_018, gVar4, mVar2), new wm.h(56, 58, R.string.text_stylehint_product_details_filter_height_019, gVar4, mVar2), new wm.h(58, 60, R.string.text_stylehint_product_details_filter_height_020, gVar4, mVar2), new wm.h(60, 62, R.string.text_stylehint_product_details_filter_height_021, gVar4, mVar2), new wm.h(62, 64, R.string.text_stylehint_product_details_filter_height_022, gVar4, mVar2), new wm.h(64, 66, R.string.text_stylehint_product_details_filter_height_023, gVar4, mVar2), new wm.h(66, 68, R.string.text_stylehint_product_details_filter_height_024, gVar4, mVar2), new wm.h(68, 70, R.string.text_stylehint_product_details_filter_height_025, gVar4, mVar2), new wm.h(72, 74, R.string.text_stylehint_product_details_filter_height_026, gVar4, mVar2), new wm.h(74, 76, R.string.text_stylehint_product_details_filter_height_027, gVar4, mVar2), new wm.h(76, 78, R.string.text_stylehint_product_details_filter_height_028, gVar4, mVar2), new wm.h(78, 80, R.string.text_stylehint_product_details_filter_height_029, gVar4, mVar2), new wm.h(80, 82, R.string.text_stylehint_product_details_filter_height_030, gVar4, mVar2), new wm.h(82, null, R.string.text_stylehint_product_details_filter_height_031, gVar4, mVar2));
        ArrayList arrayList = new ArrayList();
        for (Object obj : e10) {
            wm.h hVar = (wm.h) obj;
            if (hVar.f34818d == gender && hVar.f34819e == unit) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @NotNull
    public static wm.h c(@NotNull wm.g gender, @NotNull gk.m unit) {
        boolean z10;
        Intrinsics.checkNotNullParameter(gender, "gender");
        Intrinsics.checkNotNullParameter(unit, "unit");
        Iterator it = b(gender, unit).iterator();
        while (it.hasNext()) {
            wm.h hVar = (wm.h) it.next();
            if (hVar.f34818d == gender && hVar.f34819e == unit && hVar.f34820f) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return hVar;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
