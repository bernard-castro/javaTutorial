package rql.query;

import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Parser {

	public static void main(String[] args) {

		String query = "(foo=3|foo=bar)&price=lt=10";
		parseQuery(query);
	}

	private static Criteria parseQuery(String query) {
		Criteria criteria = null;
		StringTokenizer st = new StringTokenizer(query, "|&");
		List<String> list = new ArrayList<String>();
		while (st.hasMoreElements()) {
			String element = (String) st.nextElement();
			list.add(element);
		}
		if (list.isEmpty()) {
			criteria = checkIfValid(query);
		} else {
			criteria = checkIfValid(list.get(0));
			if (criteria != null) {
				for (int i = 1; i < list.size(); i++) {

				}
			} else {
				criteria = checkIfValid(list.get(list.size() - 1));
				if (criteria != null) {

				}
			}
		}
		return criteria;
	}

	private static Criteria checkIfValid(String element) {
		Criteria criteria = null;
		// use regular expressions
		boolean valid = performParenthesis(element);
		if (!valid) {
			criteria = performBasicOperators(element, Criteria.LT);
			if (criteria == null) {
				criteria = performBasicOperators(element, Criteria.LE);
			}
			if (criteria == null) {
				criteria = performBasicOperators(element, Criteria.GT);
			}
			if (criteria == null) {
				criteria = performBasicOperators(element, Criteria.GE);
			}
			if (criteria == null) {
				criteria = performBasicOperators(element, Criteria.EQ);
			}
			if (criteria == null) {
				criteria = performBasicOperators(element, Criteria.E);
			}
		}
		return criteria;
	}

	private static boolean performParenthesis(String element) {
		boolean valid = false;
		int idx1 = element.indexOf("(");
		if (idx1 >= 0) {
			int idx2 = element.substring(idx1 + 1).indexOf("(");
			if (idx2 < 0) {
				valid = true;
			}
		} else {
			valid = false;
		}
		if (valid) {
			idx1 = element.indexOf(")");
			if (idx1 >= 0) {
				int idx2 = element.substring(idx1 + 1).indexOf(")");
				if (idx2 < 0) {
					valid = true;
				}
			} else {
				valid = false;
			}
		}
		return valid;
	}

	private static Criteria performBasicOperators(String element,
			String operator) {
		Criteria criteria = null;
		String[] strArr = element.split(operator);
		if (strArr != null && strArr.length == 2) {
			criteria = new Criteria(operator, strArr[0], strArr[1]);
		}
		return criteria;
	}
}
