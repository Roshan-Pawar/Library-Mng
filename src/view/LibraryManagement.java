package view;

import java.awt.Container;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import model.Book;
import model.BookDao;

public class LibraryManagement extends JFrame implements ActionListener {

	Container cp;
	JLabel lblBId, lblBNm, lblBAu, lblBPr;
	JTextField txtBId, txtBNm, txtBAu, txtBPr;
	JButton btnInsert, btnUpdate, btnDelete, btnSearch, btnClear;
	BookDao dao;

	public LibraryManagement(String t) {
		super(t);
		cp = getContentPane();
		cp.setLayout(new GridLayout(7, 2, 25, 25));

		dao = new BookDao();

		lblBId = new JLabel("Book ID");
		txtBId = new JTextField();
		cp.add(lblBId);
		cp.add(txtBId);

		lblBNm = new JLabel("Book Name");
		txtBNm = new JTextField();
		cp.add(lblBNm);
		cp.add(txtBNm);

		lblBAu = new JLabel("Author Name");
		txtBAu = new JTextField();
		cp.add(lblBAu);
		cp.add(txtBAu);

		lblBPr = new JLabel("Book Price");
		txtBPr = new JTextField();
		cp.add(lblBPr);
		cp.add(txtBPr);

		btnInsert = new JButton("Insert");
		cp.add(btnInsert);

		btnUpdate = new JButton("Update");
		cp.add(btnUpdate);

		btnDelete = new JButton("Delete");
		cp.add(btnDelete);

		btnSearch = new JButton("Search");
		cp.add(btnSearch);

		btnClear = new JButton("Clear");
		cp.add(btnClear);

		btnInsert.addActionListener(this);
		btnUpdate.addActionListener(this);
		btnDelete.addActionListener(this);
		btnSearch.addActionListener(this);
		btnClear.addActionListener(this);

		setSize(400, 400);
		setVisible(true);
	}

	public static void main(String[] args) {
		new LibraryManagement("Library");
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub

		try {
			if (e.getSource() == btnInsert) {
				int i = Integer.parseInt(txtBId.getText());
				double p = Double.parseDouble(txtBPr.getText());

				Book b = new Book(i, txtBNm.getText(), txtBAu.getText(), p);
				boolean r = dao.insertBook(b);
				if (r)
					JOptionPane.showMessageDialog(this, "Record Inserted Successfully...");
				else
					JOptionPane.showMessageDialog(this, "Invalid Record...");
			} else if (e.getSource() == btnUpdate) {
				int i = Integer.parseInt(txtBId.getText());
				double p = Double.parseDouble(txtBPr.getText());

				Book b = new Book(i, null, null, p);
				boolean r = dao.updateBook(b);
				if (r)
					JOptionPane.showMessageDialog(this, "Record Updated Successfully...");
				else
					JOptionPane.showMessageDialog(this, "Invalid ID...");
			} else if (e.getSource() == btnDelete) {
				int i = Integer.parseInt(txtBId.getText());

				boolean r = dao.deleteBook(i);
				if (r)
					JOptionPane.showMessageDialog(this, "Record Deleted Successfully...");
				else
					JOptionPane.showMessageDialog(this, "Invalid ID...");
			} else if (e.getSource() == btnSearch) {
				int i = Integer.parseInt(txtBId.getText());

				ResultSet rs = dao.serachBook(i);
				if (rs.next())
					JOptionPane.showMessageDialog(this, rs.getInt(1)+" "+rs.getString(2)+"   "+rs.getString(3)+" "+rs.getDouble(4));
				else
					JOptionPane.showMessageDialog(this, "Record Not Found...");
			} else if(e.getSource() == btnClear) {
				txtBId.setText("");
				txtBNm.setText("");
				txtBAu.setText("");
				txtBPr.setText("");
			}

		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
	}
}
