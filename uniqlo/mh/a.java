package mh;

import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;

/* compiled from: ISO8601Utils.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final TimeZone f23197a = TimeZone.getTimeZone("UTC");

    public static boolean a(String str, int i10, char c10) {
        if (i10 < str.length() && str.charAt(i10) == c10) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00e5 A[Catch: IllegalArgumentException -> 0x01d2, NumberFormatException -> 0x01d4, NumberFormatException | IllegalArgumentException | IndexOutOfBoundsException -> 0x01d6, TRY_LEAVE, TryCatch #2 {NumberFormatException | IllegalArgumentException | IndexOutOfBoundsException -> 0x01d6, blocks: (B:3:0x0004, B:5:0x0016, B:6:0x0018, B:8:0x0024, B:9:0x0026, B:11:0x0036, B:13:0x003c, B:18:0x0054, B:20:0x0064, B:21:0x0066, B:23:0x0072, B:24:0x0074, B:26:0x007a, B:30:0x0084, B:35:0x0094, B:37:0x009c, B:38:0x00a0, B:40:0x00a6, B:44:0x00b3, B:47:0x00ba, B:52:0x00df, B:54:0x00e5, B:59:0x019a, B:64:0x00fa, B:65:0x0115, B:66:0x0116, B:69:0x0132, B:71:0x013f, B:74:0x0148, B:76:0x0167, B:79:0x0177, B:80:0x0199, B:81:0x0121, B:82:0x01ca, B:83:0x01d1, B:84:0x00ca, B:85:0x00cd, B:88:0x00b6), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01ca A[Catch: IllegalArgumentException -> 0x01d2, NumberFormatException -> 0x01d4, NumberFormatException | IllegalArgumentException | IndexOutOfBoundsException -> 0x01d6, TryCatch #2 {NumberFormatException | IllegalArgumentException | IndexOutOfBoundsException -> 0x01d6, blocks: (B:3:0x0004, B:5:0x0016, B:6:0x0018, B:8:0x0024, B:9:0x0026, B:11:0x0036, B:13:0x003c, B:18:0x0054, B:20:0x0064, B:21:0x0066, B:23:0x0072, B:24:0x0074, B:26:0x007a, B:30:0x0084, B:35:0x0094, B:37:0x009c, B:38:0x00a0, B:40:0x00a6, B:44:0x00b3, B:47:0x00ba, B:52:0x00df, B:54:0x00e5, B:59:0x019a, B:64:0x00fa, B:65:0x0115, B:66:0x0116, B:69:0x0132, B:71:0x013f, B:74:0x0148, B:76:0x0167, B:79:0x0177, B:80:0x0199, B:81:0x0121, B:82:0x01ca, B:83:0x01d1, B:84:0x00ca, B:85:0x00cd, B:88:0x00b6), top: B:2:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Date b(String str, ParsePosition parsePosition) {
        String str2;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int length;
        char charAt;
        try {
            int index = parsePosition.getIndex();
            int i16 = index + 4;
            int c10 = c(index, i16, str);
            if (a(str, i16, '-')) {
                i16++;
            }
            int i17 = i16 + 2;
            int c11 = c(i16, i17, str);
            if (a(str, i17, '-')) {
                i17++;
            }
            int i18 = i17 + 2;
            int c12 = c(i17, i18, str);
            boolean a10 = a(str, i18, 'T');
            if (!a10 && str.length() <= i18) {
                GregorianCalendar gregorianCalendar = new GregorianCalendar(c10, c11 - 1, c12);
                gregorianCalendar.setLenient(false);
                parsePosition.setIndex(i18);
                return gregorianCalendar.getTime();
            }
            if (a10) {
                int i19 = i18 + 1;
                int i20 = i19 + 2;
                i14 = c(i19, i20, str);
                if (a(str, i20, ':')) {
                    i20++;
                }
                int i21 = i20 + 2;
                i11 = c(i20, i21, str);
                if (a(str, i21, ':')) {
                    i21++;
                }
                if (str.length() > i21 && (charAt = str.charAt(i21)) != 'Z' && charAt != '+' && charAt != '-') {
                    i15 = i21 + 2;
                    i13 = c(i21, i15, str);
                    if (i13 > 59 && i13 < 63) {
                        i13 = 59;
                    }
                    if (a(str, i15, '.')) {
                        int i22 = i15 + 1;
                        int i23 = i22 + 1;
                        while (true) {
                            if (i23 < str.length()) {
                                char charAt2 = str.charAt(i23);
                                if (charAt2 < '0' || charAt2 > '9') {
                                    break;
                                }
                                i23++;
                            } else {
                                i23 = str.length();
                                break;
                            }
                        }
                        int min = Math.min(i23, i22 + 3);
                        i12 = c(i22, min, str);
                        int i24 = min - i22;
                        if (i24 != 1) {
                            if (i24 == 2) {
                                i12 *= 10;
                            }
                        } else {
                            i12 *= 100;
                        }
                        i15 = i23;
                    } else {
                        i12 = 0;
                    }
                    if (str.length() <= i15) {
                        char charAt3 = str.charAt(i15);
                        TimeZone timeZone = f23197a;
                        if (charAt3 == 'Z') {
                            length = i15 + 1;
                        } else {
                            if (charAt3 != '+' && charAt3 != '-') {
                                throw new IndexOutOfBoundsException("Invalid time zone indicator '" + charAt3 + "'");
                            }
                            String substring = str.substring(i15);
                            if (substring.length() < 5) {
                                substring = substring + "00";
                            }
                            length = i15 + substring.length();
                            if (!"+0000".equals(substring) && !"+00:00".equals(substring)) {
                                String str3 = "GMT" + substring;
                                timeZone = TimeZone.getTimeZone(str3);
                                String id2 = timeZone.getID();
                                if (!id2.equals(str3) && !id2.replace(":", "").equals(str3)) {
                                    throw new IndexOutOfBoundsException("Mismatching time zone indicator: " + str3 + " given, resolves to " + timeZone.getID());
                                }
                            }
                        }
                        GregorianCalendar gregorianCalendar2 = new GregorianCalendar(timeZone);
                        gregorianCalendar2.setLenient(false);
                        gregorianCalendar2.set(1, c10);
                        gregorianCalendar2.set(2, c11 - 1);
                        gregorianCalendar2.set(5, c12);
                        gregorianCalendar2.set(11, i14);
                        gregorianCalendar2.set(12, i11);
                        gregorianCalendar2.set(13, i13);
                        gregorianCalendar2.set(14, i12);
                        parsePosition.setIndex(length);
                        return gregorianCalendar2.getTime();
                    }
                    throw new IllegalArgumentException("No time zone indicator");
                }
                i10 = i14;
                i18 = i21;
            } else {
                i10 = 0;
                i11 = 0;
            }
            i12 = 0;
            i13 = 0;
            int i25 = i18;
            i14 = i10;
            i15 = i25;
            if (str.length() <= i15) {
            }
        } catch (NumberFormatException | IllegalArgumentException | IndexOutOfBoundsException e10) {
            if (str == null) {
                str2 = null;
            } else {
                str2 = "\"" + str + '\"';
            }
            String message = e10.getMessage();
            if (message == null || message.isEmpty()) {
                message = "(" + e10.getClass().getName() + ")";
            }
            ParseException parseException = new ParseException(a0.a.l("Failed to parse date [", str2, "]: ", message), parsePosition.getIndex());
            parseException.initCause(e10);
            throw parseException;
        }
    }

    public static int c(int i10, int i11, String str) {
        int i12;
        int i13;
        if (i10 >= 0 && i11 <= str.length() && i10 <= i11) {
            if (i10 < i11) {
                i13 = i10 + 1;
                int digit = Character.digit(str.charAt(i10), 10);
                if (digit >= 0) {
                    i12 = -digit;
                } else {
                    throw new NumberFormatException("Invalid number: " + str.substring(i10, i11));
                }
            } else {
                i12 = 0;
                i13 = i10;
            }
            while (i13 < i11) {
                int i14 = i13 + 1;
                int digit2 = Character.digit(str.charAt(i13), 10);
                if (digit2 >= 0) {
                    i12 = (i12 * 10) - digit2;
                    i13 = i14;
                } else {
                    throw new NumberFormatException("Invalid number: " + str.substring(i10, i11));
                }
            }
            return -i12;
        }
        throw new NumberFormatException(str);
    }
}
