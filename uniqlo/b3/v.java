package b3;

import androidx.media3.common.m;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: GaplessInfoHolder.java */
/* loaded from: classes.dex */
public final class v {

    /* renamed from: c, reason: collision with root package name */
    public static final Pattern f6541c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* renamed from: a, reason: collision with root package name */
    public int f6542a = -1;

    /* renamed from: b, reason: collision with root package name */
    public int f6543b = -1;

    public final boolean a(String str) {
        Matcher matcher = f6541c.matcher(str);
        if (matcher.find()) {
            try {
                String group = matcher.group(1);
                int i10 = d2.y.f11361a;
                int parseInt = Integer.parseInt(group, 16);
                int parseInt2 = Integer.parseInt(matcher.group(2), 16);
                if (parseInt > 0 || parseInt2 > 0) {
                    this.f6542a = parseInt;
                    this.f6543b = parseInt2;
                    return true;
                }
                return false;
            } catch (NumberFormatException unused) {
                return false;
            }
        }
        return false;
    }

    public final void b(androidx.media3.common.m mVar) {
        int i10 = 0;
        while (true) {
            m.b[] bVarArr = mVar.f4174a;
            if (i10 < bVarArr.length) {
                m.b bVar = bVarArr[i10];
                if (bVar instanceof m3.e) {
                    m3.e eVar = (m3.e) bVar;
                    if ("iTunSMPB".equals(eVar.f23078c) && a(eVar.f23079d)) {
                        return;
                    }
                } else if (bVar instanceof m3.i) {
                    m3.i iVar = (m3.i) bVar;
                    if ("com.apple.iTunes".equals(iVar.f23090b) && "iTunSMPB".equals(iVar.f23091c) && a(iVar.f23092d)) {
                        return;
                    }
                } else {
                    continue;
                }
                i10++;
            } else {
                return;
            }
        }
    }
}
