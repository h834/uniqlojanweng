package p5;

import androidx.work.impl.WorkDatabase;

/* compiled from: PreferenceDao_Impl.java */
/* loaded from: classes.dex */
public final class f extends n4.e<d> {
    public f(WorkDatabase workDatabase) {
        super(workDatabase);
    }

    @Override // n4.s
    public final String c() {
        return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
    }

    @Override // n4.e
    public final void e(r4.f fVar, d dVar) {
        d dVar2 = dVar;
        String str = dVar2.f27049a;
        if (str == null) {
            fVar.f0(1);
        } else {
            fVar.o(1, str);
        }
        Long l10 = dVar2.f27050b;
        if (l10 == null) {
            fVar.f0(2);
        } else {
            fVar.J(2, l10.longValue());
        }
    }
}
